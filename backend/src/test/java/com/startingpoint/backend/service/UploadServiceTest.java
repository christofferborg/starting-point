package com.startingpoint.backend.service;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import javax.sound.sampled.AudioFileFormat;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import static org.junit.jupiter.api.Assertions.*;

class UploadServiceTest {

    @Test
    void shouldRejectZipWithFileInSubfolder() throws IOException {
        MockMultipartFile zipFile = zipWith("drums/Kick.wav");

        UploadService uploadService = new UploadService();
        assertThrows(IllegalArgumentException.class, () -> uploadService.validateZip(zipFile));
    }

    private MockMultipartFile zipWith(String entryName) throws IOException {
        return zipWith(entryName, new byte[] {1, 2, 3});
    }

    private MockMultipartFile zipWith(String entryName, byte[] content) throws IOException {
        ByteArrayOutputStream recording = new ByteArrayOutputStream();
        try (ZipOutputStream zip = new ZipOutputStream(recording)) {
            zip.putNextEntry(new ZipEntry(entryName));
            zip.write(content);
            zip.closeEntry();
        }
        return new MockMultipartFile("file", "test.zip", "application/zip", recording.toByteArray());
    }

    @Test void shouldIgnoreNonWavFiles() throws IOException {
        MockMultipartFile zipFile = zipWith("notes.txt");
        UploadService uploadService = new UploadService();

        assertDoesNotThrow(() -> uploadService.validateZip(zipFile));
    }

    private byte[] wavBytes(float sampleRate, int bits, int channels) throws IOException {
        AudioFormat format = new AudioFormat(sampleRate, bits, channels, true, false);
        int frameSize = bits / 8 * channels;
        byte[] silence = new byte[frameSize * 100];
        AudioInputStream audio = new AudioInputStream(
                new ByteArrayInputStream(silence), format, 100);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        AudioSystem.write(audio, AudioFileFormat.Type.WAVE, out);
        return out.toByteArray();
    }

    @Test void shouldIgnoreMacMetadataInFolder() throws IOException {
        MockMultipartFile zipFile = zipWith("__MACOSX/._Kick.wav");
        UploadService uploadService = new UploadService();

        assertDoesNotThrow(() -> uploadService.validateZip(zipFile));
    }

    @Test
    void shouldAcceptMono24Bit48kHzWav() throws IOException {
        MockMultipartFile zipFile = zipWith("Kick.wav", wavBytes(48000, 24, 1));
        UploadService uploadService = new UploadService();

        assertDoesNotThrow(() -> uploadService.validateZip(zipFile));
    }

    @Test
    void shouldRejectStereo24Bit48kHzWav() throws IOException {
        MockMultipartFile zipFile = zipWith("Kick.wav", wavBytes(48000, 24, 2));
        UploadService uploadService = new UploadService();

        assertThrows(IllegalArgumentException.class, () -> uploadService.validateZip(zipFile));
    }

    @Test
    void shouldAcceptMono16Bit44kHzWav() throws IOException {
        MockMultipartFile zipFile = zipWith("Kick.wav", wavBytes(44100, 16, 1));
        UploadService uploadService = new UploadService();

        assertDoesNotThrow(() -> uploadService.validateZip(zipFile));
    }

    @Test
    void shouldRejectStereo8Bit() throws IOException {
        MockMultipartFile zipFile = zipWith("Kick.wav", wavBytes(48000, 8, 1));
        UploadService uploadService = new UploadService();

        assertThrows(IllegalArgumentException.class, () -> uploadService.validateZip(zipFile));
    }

    @Test
    void shouldReject22kHzWav() throws IOException {
        MockMultipartFile zipFile = zipWith("Kick.wav", wavBytes(22050, 24, 1));
        UploadService uploadService = new UploadService();

        assertThrows(IllegalArgumentException.class, () -> uploadService.validateZip(zipFile));
    }

}