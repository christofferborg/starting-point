package com.startingpoint.backend.service;

import com.startingpoint.backend.model.InstrumentType;
import com.startingpoint.backend.model.TrackMapping;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class NamingServiceTest {

    private final NamingService service = new NamingService();

    @Test
    void shouldNameSingleFileWithoutNumber() {
        List<TrackMapping> mappings = List.of(
                new TrackMapping("Kick.wav", InstrumentType.KICK_IN));

        assertEquals(Map.of("Kick.wav", "01_Kick In.wav"), service.createOutputNames(mappings));
    }

    @Test
    void shouldOrderByInstrumentNotByMappingOrder() {
        List<TrackMapping> mappings = List.of(
                new TrackMapping("Snare.wav", InstrumentType.SNARE_TOP),
                new TrackMapping("Kick.wav", InstrumentType.KICK_IN));

        assertEquals(Map.of(
                "Kick.wav", "01_Kick In.wav",
                "Snare.wav", "02_Snare Top.wav"), service.createOutputNames(mappings));
    }

    @Test
    void shouldNumberFilesWhenSameInstrumentHasSeveral() {
        List<TrackMapping> mappings = List.of(
                new TrackMapping("OH L.wav", InstrumentType.OVERHEAD),
                new TrackMapping("OH R.wav", InstrumentType.OVERHEAD));

        assertEquals(Map.of(
                "OH L.wav", "01_Overhead 1.wav",
                "OH R.wav", "02_Overhead 2.wav"), service.createOutputNames(mappings));
    }

    @Test
    void shouldKeepOriginalNameForNone() {
        List<TrackMapping> mappings = List.of(
                new TrackMapping("Kick.wav", InstrumentType.KICK_IN),
                new TrackMapping("click.wav", InstrumentType.NONE));

        assertEquals(Map.of(
                "Kick.wav", "01_Kick In.wav",
                "click.wav", "click.wav"), service.createOutputNames(mappings));
    }

}