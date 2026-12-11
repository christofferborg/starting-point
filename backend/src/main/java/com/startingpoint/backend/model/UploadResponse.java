package com.startingpoint.backend.model;

import java.util.List;

public record UploadResponse(String uploadId, List<String> files) {
}
