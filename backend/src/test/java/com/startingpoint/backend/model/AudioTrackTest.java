package com.startingpoint.backend.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AudioTrackTest {

    @Test
    void getOriginalFilename() {
        AudioTrack audioTrack = new AudioTrack("Rack.wav", InstrumentType.TOM, 1);
        String tom = audioTrack.getOriginalFilename();
        assertEquals("Rack.wav", tom);
    }
}