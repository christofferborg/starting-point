package com.startingpoint.backend.service;

import com.startingpoint.backend.model.InstrumentType;
import com.startingpoint.backend.model.TrackMapping;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class JobService {

    private final TrackMappingService trackMappingService;
    private final NamingService namingService;
    private final PythonProcessAdapter pythonProcessAdapter;
    private final Path storageDir;

    public JobService(TrackMappingService trackMappingService,
                      NamingService namingService,
                      PythonProcessAdapter pythonProcessAdapter,
                      @Value("${starting-point.storage-dir}") String storageDir) {
        this.trackMappingService = trackMappingService;
        this.namingService = namingService;
        this.pythonProcessAdapter = pythonProcessAdapter;
        this.storageDir = Path.of(storageDir);
    }

    public Path runJob(String uploadId, List<TrackMapping> mappings)
            throws IOException, InterruptedException {
        Path uploadDir = storageDir.resolve(uploadId);
        Path inputDir = uploadDir.resolve("input");
        Path outputDir = uploadDir.resolve("output");
        Files.createDirectories(outputDir);

        List<String> uploadedFiles = new ArrayList<>();
        try (DirectoryStream<Path> files = Files.newDirectoryStream(inputDir)) {
            for (Path file : files) {
                uploadedFiles.add(file.getFileName().toString());
            }
        }

        trackMappingService.validateMapping(uploadedFiles, mappings);
        Map<String, String> names = namingService.createOutputNames(mappings);

        for (TrackMapping mapping : mappings) {
            Path input = inputDir.resolve(mapping.file());
            Path output = outputDir.resolve(names.get(mapping.file()));

            if (mapping.instrument() == InstrumentType.NONE) {
                Files.copy(input, output);
            } else {
                try {
                    pythonProcessAdapter.process(input, mapping.instrument(), output);
                } catch (DspFailedException e) {
                    System.err.println(e.getMessage());
                    Files.copy(input, outputDir.resolve(mapping.file()));
                }
            }
        }

        return outputDir;
    }
}