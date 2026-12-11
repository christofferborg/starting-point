package com.startingpoint.backend.service;

import com.startingpoint.backend.model.InstrumentType;
import com.startingpoint.backend.model.TrackMapping;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class NamingService {

    public Map<String, String> createOutputNames(List<TrackMapping> mappings) {
        Map<String, String> names = new HashMap<>();
        int prefix = 1;

        for (InstrumentType type : InstrumentType.values()) {
            if (type == InstrumentType.NONE) {
                continue;
            }

            List<String> files = new ArrayList<>();
            for (TrackMapping mapping : mappings) {
                if (mapping.instrument() == type) {
                    files.add(mapping.file());
                }
            }

            for (int i = 0; i < files.size(); i++) {
                String name = type.getDisplayName();
                if (files.size() > 1) {
                    name = name + " " + (i + 1);
                }
                names.put(files.get(i), String.format("%02d_%s.wav", prefix, name));
                prefix++;
            }
        }

        for (TrackMapping mapping : mappings) {
            if (mapping.instrument() == InstrumentType.NONE) {
                names.put(mapping.file(), mapping.file());
            }
        }

        return names;
    }
}