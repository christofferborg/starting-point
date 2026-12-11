package com.startingpoint.backend.model;

public enum InstrumentType {
    KICK_IN("Kick In"),
    SNARE_TOP("Snare Top"),
    TOM("Tom"),
    HIHAT("Hihat"),
    RIDE("Ride"),
    OVERHEAD("Overhead"),
    ROOM("Room"),
    BASS("Bass"),
    RHYTHM_GUITAR("Rhythm Guitar"),
    VOCALS("Vocals"),
    NONE("None");

    private final String displayName;

    InstrumentType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}