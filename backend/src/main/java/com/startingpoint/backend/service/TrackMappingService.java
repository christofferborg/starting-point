package com.startingpoint.backend.service;

import com.startingpoint.backend.model.AudioTrack;
import com.startingpoint.backend.model.TrackMapping;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class TrackMappingService {

    public boolean isValidMapping(List<AudioTrack> tracks) {

        for (int i = 0; i < tracks.size(); i++) {
            AudioTrack currentTrack = tracks.get(i);
            for (int j = i + 1; j < tracks.size(); j++) {
                AudioTrack currentTrackJ = tracks.get(j);
                if (currentTrack.getInstrumentType() == currentTrackJ.getInstrumentType()) {
                    if (currentTrack.getTrackNumber() == currentTrackJ.getTrackNumber()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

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
