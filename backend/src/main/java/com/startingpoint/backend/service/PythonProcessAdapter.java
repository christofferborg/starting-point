package com.startingpoint.backend.service;

import com.startingpoint.backend.model.InstrumentType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

@Service
public class PythonProcessAdapter {

    private final String pythonCommand;
    private final String scriptPath;
    private final long timeoutSeconds;

    public PythonProcessAdapter(@Value("${starting-point.python-command}") String pythonCommand,
                                @Value("${starting-point.dsp-script}") String scriptPath,
                                @Value("${starting-point.dsp-timeout-seconds}") long timeoutSeconds) {
        this.pythonCommand = pythonCommand;
        this.scriptPath = scriptPath;
        this.timeoutSeconds = timeoutSeconds;
    }

    public void process(Path input, InstrumentType instrument, Path output)
            throws IOException, InterruptedException {
        ProcessBuilder builder = new ProcessBuilder(
                pythonCommand,
                scriptPath,
                input.toString(),
                instrument.name(),
                output.toString());
        builder.inheritIO();

        Process process = builder.start();
        boolean finished = process.waitFor(timeoutSeconds, TimeUnit.SECONDS);

        if (!finished) {
            process.destroyForcibly();
            process.waitFor();
            Files.deleteIfExists(output);
            throw new DspFailedException(
                    "DSP timed out for " + input.getFileName() + " after " + timeoutSeconds + " seconds");
        }

        int exitCode = process.exitValue();

        if (exitCode != 0) {
            Files.deleteIfExists(output);
            throw new DspFailedException(
                    "DSP failed for " + input.getFileName() + " (exit code " + exitCode + ")");
        }

        if (!Files.exists(output)) {
            throw new DspFailedException(
                    "DSP reported success but wrote no output for " + input.getFileName());
        }
    }
}