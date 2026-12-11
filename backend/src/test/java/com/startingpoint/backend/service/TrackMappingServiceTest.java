package com.startingpoint.backend.service;

import com.startingpoint.backend.model.AudioTrack;
import com.startingpoint.backend.model.InstrumentType;
import com.startingpoint.backend.model.TrackMapping;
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

    @Test
    void shouldAcceptMappingWhereEveryFileIsMappedOnce() {
        List<String> uploaded = List.of("Kick.wav", "Snare.wav");
        List<TrackMapping> mappings = List.of(
                new TrackMapping("Kick.wav", InstrumentType.KICK_IN),
                new TrackMapping("Snare.wav", InstrumentType.NONE));

        assertDoesNotThrow(() -> service.validateMapping(uploaded, mappings));
    }

    @Test
    void shouldRejectMappingWithMissingFile() {
        List<String> uploaded = List.of("Kick.wav", "Snare.wav");
        List<TrackMapping> mappings = List.of(
                new TrackMapping("Kick.wav", InstrumentType.KICK_IN));

        assertThrows(IllegalArgumentException.class, () -> service.validateMapping(uploaded, mappings));
    }

    @Test void shouldRejectMappingsWithSameFileTwice() {
        List<String> uploaded = List.of("Kick.wav", "Snare.wav");
        List<TrackMapping> mappings = List.of(
                new TrackMapping("Kick.wav", InstrumentType.KICK_IN),
                new TrackMapping("Kick.wav", InstrumentType.NONE));

        assertThrows(IllegalArgumentException.class, () -> service.validateMapping(uploaded, mappings));
    }




}