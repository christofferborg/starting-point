package com.startingpoint.backend.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/uploads")
public class UploadController {

    @PostMapping
    public String uploadFile(@RequestParam("file") MultipartFile file) {
        return "Received file: " + file.getOriginalFilename();
    }

}
