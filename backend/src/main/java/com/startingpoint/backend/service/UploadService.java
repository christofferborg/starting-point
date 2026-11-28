package com.startingpoint.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Service
public class UploadService {

    void validateZip(MultipartFile file) throws IOException {
        if(file.isEmpty()) {
            throw new IllegalArgumentException("The uploaded file is empty.");
        }

        try (ZipInputStream zip = new ZipInputStream(file.getInputStream())) {
            ZipEntry entry = zip.getNextEntry();
            while (entry !=null) {
                entry = zip.getNextEntry();
            }

        }
    }
}
