package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SampleFileLoaderTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldLoadValidRecords() throws IOException {
        Path file = tempDir.resolve("samples.txt");

        Files.write(
                file,
                List.of(
                        "id;label;source;featureCount;status",
                        "S-101;cat;camera-1;128;READY",
                        "S-102;dog;camera-2;256;NEW"
                ),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();

        LoadResult result = loader.load(file);

        assertEquals(2, result.getRecords().size());
        assertTrue(result.getErrors().isEmpty());

        assertEquals("S-101", result.getRecords().get(0).getId());
        assertEquals(128, result.getRecords().get(0).getFeatureCount());
        assertEquals(SampleStatus.READY, result.getRecords().get(0).getStatus());
    }

    @Test
    void shouldSkipInvalidRecordsAndCollectErrors() throws IOException {
        Path file = tempDir.resolve("invalid-samples.txt");

        Files.write(
                file,
                List.of(
                        "id;label;source;featureCount;status",
                        "S-101;cat;camera-1;128;READY",
                        "S-102;dog;camera-2;abc;NEW",
                        "S-103;bird;camera-3;64;READY",
                        "S-104;fish;camera-4;0;NEW",
                        "S-105;horse;camera-5;256;UNKNOWN"
                ),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();

        LoadResult result = loader.load(file);

        assertEquals(2, result.getRecords().size());
        assertEquals(3, result.getErrors().size());

        assertEquals("S-101", result.getRecords().get(0).getId());
        assertEquals("S-103", result.getRecords().get(1).getId());

        assertEquals(3, result.getErrors().get(0).getLineNumber());
        assertEquals("featureCount", result.getErrors().get(0).getField());

        assertEquals(5, result.getErrors().get(1).getLineNumber());
        assertEquals("featureCount", result.getErrors().get(1).getField());

        assertEquals(6, result.getErrors().get(2).getLineNumber());
        assertEquals("status", result.getErrors().get(2).getField());
    }

    @Test
    void shouldDetectIncorrectNumberOfFields() throws IOException {
        Path file = tempDir.resolve("wrong-fields.txt");

        Files.write(
                file,
                List.of(
                        "id;label;source;featureCount;status",
                        "S-101;cat;camera-1;128;READY",
                        "S-102;dog;camera-2;NEW",
                        "S-103;bird;camera-3;64;READY"
                ),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();

        LoadResult result = loader.load(file);

        assertEquals(2, result.getRecords().size());
        assertEquals(1, result.getErrors().size());

        assertEquals(3, result.getErrors().get(0).getLineNumber());
        assertEquals("line", result.getErrors().get(0).getField());
    }

    @Test
    void shouldThrowExceptionWhenFileDoesNotExist() {
        Path file = tempDir.resolve("missing.txt");

        SampleFileLoader loader = new SampleFileLoader();

        assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );
    }

    @Test
    void shouldThrowExceptionWhenHeaderIsInvalid() throws IOException {
        Path file = tempDir.resolve("wrong-header.txt");

        Files.write(
                file,
                List.of(
                        "id;name;source;featureCount;status",
                        "S-101;cat;camera-1;128;READY"
                ),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();

        assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );
    }

    @Test
    void shouldThrowExceptionWhenFileIsEmpty() throws IOException {
        Path file = tempDir.resolve("empty.txt");

        Files.write(
                file,
                List.of(),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();

        assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );
    }

    @Test
    void shouldDetectEmptyFields() throws IOException {
        Path file = tempDir.resolve("empty-field.txt");

        Files.write(
                file,
                List.of(
                        "id;label;source;featureCount;status",
                        "S-101;cat;camera-1;128;READY",
                        "S-102;;camera-2;64;NEW",
                        "S-103;bird;camera-3;32;READY"
                ),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();

        LoadResult result = loader.load(file);

        assertEquals(2, result.getRecords().size());
        assertEquals(1, result.getErrors().size());

        assertEquals(3, result.getErrors().get(0).getLineNumber());
        assertEquals("fields", result.getErrors().get(0).getField());
    }

    @Test
    void shouldReadUnicodeCharacters() throws IOException {
        Path file = tempDir.resolve("unicode.txt");

        Files.write(
                file,
                List.of(
                        "id;label;source;featureCount;status",
                        "S-101;кошка;камера-1;128;READY",
                        "S-102;собака;камера-2;256;NEW"
                ),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();

        LoadResult result = loader.load(file);

        assertEquals(2, result.getRecords().size());
        assertTrue(result.getErrors().isEmpty());

        assertEquals("кошка", result.getRecords().get(0).getLabel());
        assertEquals("собака", result.getRecords().get(1).getLabel());
        assertEquals("камера-1", result.getRecords().get(0).getSource());
    }

    @Test
    void shouldSkipBlankLines() throws IOException {
        Path file = tempDir.resolve("blank-lines.txt");

        Files.write(
                file,
                List.of(
                        "id;label;source;featureCount;status",
                        "S-101;cat;camera-1;128;READY",
                        "",
                        "   ",
                        "S-102;dog;camera-2;256;NEW"
                ),
                StandardCharsets.UTF_8
        );

        SampleFileLoader loader = new SampleFileLoader();

        LoadResult result = loader.load(file);

        assertEquals(2, result.getRecords().size());
        assertTrue(result.getErrors().isEmpty());

        assertEquals("S-101", result.getRecords().get(0).getId());
        assertEquals("S-102", result.getRecords().get(1).getId());
    }
}
