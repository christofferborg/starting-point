package com.startingpoint.backend.controller;

import com.startingpoint.backend.model.UploadResponse;
import com.startingpoint.backend.service.UploadService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/uploads")
public class UploadController {

    private final UploadService uploadService;
    private final Path storageDir;

    public UploadController(UploadService uploadService,
                            @Value("${starting-point.storage-dir}") String storageDir) {
        this.uploadService = uploadService;
        this.storageDir = Path.of(storageDir);
    }

    @PostMapping
    public UploadResponse uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        List<String> files = uploadService.validateZip(file);

        String uploadId = UUID.randomUUID().toString();
        Path inputDir = storageDir.resolve(uploadId).resolve("input");
        Files.createDirectories(inputDir);

        uploadService.saveFiles(file, files, inputDir);

        return new UploadResponse(uploadId, files);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleInvalidUpload(IllegalArgumentException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("error", "INVALID_UPLOAD", "message", e.getMessage()));
    }
}
