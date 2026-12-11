package com.startingpoint.backend.service;

import com.startingpoint.backend.model.InstrumentType;
import com.startingpoint.backend.model.TrackMapping;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrackMappingServiceTest {
    private final TrackMappingService service = new TrackMappingService();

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

    @Test
    void shouldRejectMappingsWithSameFileTwice() {
        List<String> uploaded = List.of("Kick.wav");
        List<TrackMapping> mappings = List.of(
                new TrackMapping("Kick.wav", InstrumentType.KICK_IN),
                new TrackMapping("Kick.wav", InstrumentType.NONE));

        assertThrows(IllegalArgumentException.class, () -> service.validateMapping(uploaded, mappings));
    }

    @Test
    void shouldRejectMappingsWithUnknownFile() {
        List<String> uploaded = List.of("Kick.wav");
        List<TrackMapping> mappings = List.of(
                new TrackMapping("Kick.wav", InstrumentType.KICK_IN),
                new TrackMapping("../secret.wav", InstrumentType.NONE));

        assertThrows(IllegalArgumentException.class, () -> service.validateMapping(uploaded, mappings));
    }




}