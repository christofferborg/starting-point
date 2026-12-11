package com.startingpoint.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Service
public class UploadService {

    public List<String> validateZip(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("The uploaded file is empty.");
        }
        List<String> acceptedFiles = new ArrayList<>();
        try (ZipInputStream zip = new ZipInputStream(file.getInputStream())) {
            ZipEntry entry = zip.getNextEntry();
            while (entry != null) {
                String name = entry.getName();

                if (!shouldIgnore(name)) {
                    if (name.contains("/")) {
                        throw new IllegalArgumentException(
                                "The file " + name + " is inside a folder. Put all WAV-files directly in the ZIP-file.");
                    }
                    checkWavFormat(name, zip);
                    acceptedFiles.add(name);
                }
                entry = zip.getNextEntry();
            }

        }
        if (acceptedFiles.isEmpty()) {
            throw new IllegalArgumentException(
                    "The ZIP-file contains no WAV-files.");
        }
        return acceptedFiles;
    }

    public void saveFiles(MultipartFile file, List<String> names, Path targetDir) throws IOException {
        try (ZipInputStream zip = new ZipInputStream(file.getInputStream())) {
            ZipEntry entry = zip.getNextEntry();
            while (entry != null) {
                String name = entry.getName();
                if (names.contains(name)) {
                    Files.copy(zip, targetDir.resolve(name));
                }
                entry = zip.getNextEntry();
            }
        }
    }

    private void checkWavFormat(String name, ZipInputStream zip) throws IOException {
        AudioFormat format;
        try {
            format = AudioSystem.getAudioFileFormat(new BufferedInputStream(zip)).getFormat();
        } catch (UnsupportedAudioFileException e) {
            throw new IllegalArgumentException("The file " + name + " is not a readable WAV-file.");
        }

        if (format.getChannels() != 1) {
            throw new IllegalArgumentException("The file " + name + " must be mono.");
        }

        if (format.getSampleSizeInBits() != 24 && format.getSampleSizeInBits() != 16) {
            throw new IllegalArgumentException("The file " + name + " must be 24-bit or 16-bit.");
        }

        if (format.getSampleRate() != 48000 && format.getSampleRate() != 44100) {
            throw new IllegalArgumentException("The file " + name + " must be 48 or 44.1 kHz.");
        }
    }

    private boolean shouldIgnore(String name) {
        if (name.startsWith("__MACOSX/")) {
            return true;
        }
        if (name.startsWith("._")) {
            return true;
        }
        return !name.toLowerCase()
                .endsWith(".wav");
    }
}



