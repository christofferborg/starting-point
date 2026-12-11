package com.startingpoint.backend.service;

import com.startingpoint.backend.model.TrackMapping;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class TrackMappingService {

    public void validateMapping(List<String> uploadedFiles, List<TrackMapping> mappings) {
        Set<String> mappedFiles = new HashSet<>();

        for (TrackMapping mapping : mappings) {
            String file = mapping.file();

            if (!uploadedFiles.contains(file)) {
                throw new IllegalArgumentException("The file " + file + " is not part of the upload.");
            }
            if (!mappedFiles.add(file)) {
                throw new IllegalArgumentException("The file " + file + " is mapped more than once.");
            }
        }

        if (mappedFiles.size() != uploadedFiles.size()) {
            throw new IllegalArgumentException("Every file must be given an instrument or NONE.");
        }
    }

}
