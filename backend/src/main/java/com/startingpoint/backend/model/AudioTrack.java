package com.startingpoint.backend.model;

public class AudioTrack {
    private final String originalFilename;
    private final InstrumentType instrumentType;
    private final int trackNumber;

    public AudioTrack(String originalFilename, InstrumentType instrumentType, int trackNumber) {
        this.originalFilename = originalFilename;
        this.instrumentType = instrumentType;
        this.trackNumber = trackNumber;

    }

    public String getOriginalFilename() {
        return originalFilename;
    }

    public InstrumentType getInstrumentType() {
        return instrumentType;
    }

    public int getTrackNumber() {
        return trackNumber;
    }
}
