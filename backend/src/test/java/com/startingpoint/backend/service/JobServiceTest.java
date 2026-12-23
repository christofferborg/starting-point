package com.startingpoint.backend.service;

import com.startingpoint.backend.model.InstrumentType;
import com.startingpoint.backend.model.TrackMapping;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JobServiceTest {

    @Test
    void shouldProcessMappedFilesAndCopyNoneFiles(@TempDir Path tempDir) throws Exception {
        Path inputDir = tempDir.resolve("abc").resolve("input");
        Files.createDirectories(inputDir);
        Files.write(inputDir.resolve("Kick.wav"), new byte[] {1, 2, 3});
        Files.write(inputDir.resolve("click.wav"), new byte[] {4, 5, 6});

        Path script = tempDir.resolve("copy.py");
        Files.writeString(script, """
            import shutil, sys
            shutil.copyfile(sys.argv[1], sys.argv[3])
            """);

        JobService jobService = new JobService(
                new TrackMappingService(),
                new NamingService(),
                new PythonProcessAdapter("python3", script.toString(), 5),
                tempDir.toString());

        Path outputDir = jobService.runJob("abc", List.of(
                new TrackMapping("Kick.wav", InstrumentType.KICK_IN),
                new TrackMapping("click.wav", InstrumentType.NONE)));

        assertArrayEquals(new byte[] {1, 2, 3}, Files.readAllBytes(outputDir.resolve("01 Kick In.wav")));
        assertArrayEquals(new byte[] {4, 5, 6}, Files.readAllBytes(outputDir.resolve("click.wav")));
    }

}