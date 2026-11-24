package com.startingpoint.backend.service;

import com.startingpoint.backend.model.AudioTrack;
import com.startingpoint.backend.model.InstrumentType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrackMappingServiceTest {
    private final TrackMappingService service = new TrackMappingService();
    @Test
    void shouldRejectDuplicateTrackNumbers() {
        AudioTrack rackTom = new AudioTrack("Rack.wav", InstrumentType.TOM, 1);
        AudioTrack floorTom = new AudioTrack("Floor.wav", InstrumentType.TOM, 1);
        List<AudioTrack> tracks = List.of(rackTom, floorTom);
        assertFalse(service.isValidMapping(tracks));
    }

    @Test
    void shouldAcceptDifferentTrackNumbers() {
        AudioTrack rackTom = new AudioTrack("Rack.wav", InstrumentType.TOM, 1);
        AudioTrack floorTom = new AudioTrack("Floor.wav", InstrumentType.TOM, 2);
        List<AudioTrack> tracks = List.of(rackTom, floorTom);
        assertTrue(service.isValidMapping(tracks));

    }




}