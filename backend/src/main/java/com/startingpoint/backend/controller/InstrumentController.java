package com.startingpoint.backend.controller;

import com.startingpoint.backend.model.InstrumentType;
import com.startingpoint.backend.service.InstrumentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/instruments")
public class InstrumentController {
    private final InstrumentService instrumentService;

    public InstrumentController(InstrumentService instrumentService) {
        this.instrumentService = instrumentService;
    }

    @GetMapping
    public List<InstrumentType> getSupportedInstruments() {
        return instrumentService.getSupportedInstruments();
    }
}