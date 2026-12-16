package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FilePreparationTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldCreateTemporaryFile() {
        assertTrue(Files.exists(tempDir));
    }

    @Test
    void shouldCreateAndWriteTemporaryFile() throws IOException {
        Path file = tempDir.resolve("samples.txt");

        Files.writeString(
                file,
                "S-101;cat;camera-1;128;READY",
                StandardCharsets.UTF_8
        );

        assertTrue(Files.exists(file));

        String content = Files.readString(file, StandardCharsets.UTF_8);

        assertEquals(
                "S-101;cat;camera-1;128;READY",
                content
        );
    }

    @Test
    void shouldReadNumbersFromFile() throws IOException {
        Path file = tempDir.resolve("numbers.txt");

        Files.write(
                file,
                List.of("10", "bad", "20"),
                StandardCharsets.UTF_8
        );

        List<String> lines = Files.readAllLines(
                file,
                StandardCharsets.UTF_8
        );

        assertEquals(3, lines.size());
        assertEquals("10", lines.get(0));
        assertEquals("bad", lines.get(1));
        assertEquals("20", lines.get(2));

        List<Integer> numbers = new ArrayList<>();

        for (String line : lines) {
            try {
                numbers.add(Integer.parseInt(line));
            } catch (NumberFormatException e) {
                // Некорректную строку пропускаем
            }
        }

        assertEquals(List.of(10, 20), numbers);
    }

    @Test
    void shouldThrowNumberFormatExceptionForInvalidNumber() {
        assertThrows(
                NumberFormatException.class,
                () -> Integer.parseInt("bad")
        );
    }
}