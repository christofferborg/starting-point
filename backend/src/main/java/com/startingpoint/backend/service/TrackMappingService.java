package com.startingpoint.backend.service;

import com.startingpoint.backend.model.AudioTrack;
import org.springframework.stereotype.Service;

import java.util.List;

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

}
