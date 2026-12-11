package com.startingpoint.backend.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InstrumentTypeTest {

    @Test
    void shouldHaveReadableDisplayNames() {
        assertEquals("Kick In", InstrumentType.KICK_IN.getDisplayName());
        assertEquals("Rhythm Guitar", InstrumentType.RHYTHM_GUITAR.getDisplayName());
    }

}