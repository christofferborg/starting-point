package com.startingpoint.backend.service;

import com.startingpoint.backend.model.InstrumentType;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class InstrumentService {

    public List<InstrumentType> getSupportedInstruments() {
        return Arrays.asList(InstrumentType.values());
    }
}
