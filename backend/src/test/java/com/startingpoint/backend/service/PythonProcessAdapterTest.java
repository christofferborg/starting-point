package com.startingpoint.backend.service;

import com.startingpoint.backend.model.InstrumentType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PythonProcessAdapterTest {

    @Test
    void shouldRunScriptAndProduceOutput(@TempDir Path tempDir) throws Exception {
        Path script = tempDir.resolve("copy.py");
        Files.writeString(script, """
            import shutil, sys
            shutil.copyfile(sys.argv[1], sys.argv[3])
            """);

        Path input = tempDir.resolve("in.wav");
        Files.write(input, new byte[] {1, 2, 3});
        Path output = tempDir.resolve("out.wav");

        PythonProcessAdapter adapter = new PythonProcessAdapter("python3", script.toString(), 5);
        adapter.process(input, InstrumentType.KICK_IN, output);

        assertArrayEquals(new byte[] {1, 2, 3}, Files.readAllBytes(output));
    }

    @Test
    void shouldThrowAndDeletePartialOutputWhenScriptFails(@TempDir Path tempDir) throws Exception {
        Path script = tempDir.resolve("fail.py");
        Files.writeString(script, """
            import sys
            open(sys.argv[3], "wb").write(b"half")
            sys.exit(1)
            """);

        Path input = tempDir.resolve("in.wav");
        Files.write(input, new byte[] {1, 2, 3});
        Path output = tempDir.resolve("out.wav");

        PythonProcessAdapter adapter = new PythonProcessAdapter("python3", script.toString(), 5);

        assertThrows(DspFailedException.class,
                () -> adapter.process(input, InstrumentType.KICK_IN, output));
        assertFalse(Files.exists(output));
    }

    @Test
    void shouldStopScriptAndDeletePartialOutputOnTimeout(@TempDir Path tempDir) throws Exception {
        Path script = tempDir.resolve("hang.py");
        Files.writeString(script, """
            import sys, time
            open(sys.argv[3], "wb").write(b"half")
            time.sleep(30)
            """);

        Path input = tempDir.resolve("in.wav");
        Files.write(input, new byte[] {1, 2, 3});
        Path output = tempDir.resolve("out.wav");

        PythonProcessAdapter adapter = new PythonProcessAdapter("python3", script.toString(), 1);

        assertThrows(DspFailedException.class,
                () -> adapter.process(input, InstrumentType.KICK_IN, output));
        assertFalse(Files.exists(output));
    }

    @Test
    void shouldThrowWhenScriptSucceedsButWritesNoOutput(@TempDir Path tempDir) throws Exception {
        Path script = tempDir.resolve("nothing.py");
        Files.writeString(script, """
            import sys
            sys.exit(0)
            """);

        Path input = tempDir.resolve("in.wav");
        Files.write(input, new byte[] {1, 2, 3});
        Path output = tempDir.resolve("out.wav");

        PythonProcessAdapter adapter = new PythonProcessAdapter("python3", script.toString(), 5);

        assertThrows(DspFailedException.class,
                () -> adapter.process(input, InstrumentType.KICK_IN, output));
    }

}