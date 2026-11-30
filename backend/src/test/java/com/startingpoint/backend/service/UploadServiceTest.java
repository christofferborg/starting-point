package com.startingpoint.backend.service;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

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
        ByteArrayOutputStream recording = new ByteArrayOutputStream();
        try (ZipOutputStream zip = new ZipOutputStream(recording)) {
            zip.putNextEntry(new ZipEntry(entryName));
            zip.write(new byte[] {1, 2, 3});
            zip.closeEntry();
            return new MockMultipartFile("file", "test.zip", "application/zip", recording.toByteArray());
        }
    }

    @Test void shouldIgnoreNonWavFiles() throws IOException {
        MockMultipartFile zipFile = zipWith("notes.txt");
        UploadService uploadService = new UploadService();

        assertDoesNotThrow(() -> uploadService.validateZip(zipFile));
    }

    @Test void shouldIgnoreMacMetadataInFolder() throws IOException {
        MockMultipartFile zipFile = zipWith("__MACOSX/._Kick.wav");
        UploadService uploadService = new UploadService();

        assertDoesNotThrow(() -> uploadService.validateZip(zipFile));
    }

}