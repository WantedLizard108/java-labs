package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SampleIdTest {

    @Test
    void sampleIdsWithSameDataShouldBeEqual() {
        SampleId id1 = new SampleId("Iris", 15);
        SampleId id2 = new SampleId("Iris", 15);

        assertEquals(id1, id2);
    }

    @Test
    void sampleIdsWithDifferentDataShouldNotBeEqual() {
        SampleId id1 = new SampleId("Iris", 15);
        SampleId id2 = new SampleId("Iris", 16);

        assertNotEquals(id1, id2);
    }

    @Test
    void sampleIdsWithDifferentDatasetNamesShouldNotBeEqual() {
        SampleId id1 = new SampleId("Iris", 15);
        SampleId id2 = new SampleId("Titanic", 15);

        assertNotEquals(id1, id2);
    }

    @Test
    void equalSampleIdsShouldHaveSameHashCode() {
        SampleId id1 = new SampleId("Iris", 15);
        SampleId id2 = new SampleId("Iris", 15);

        assertEquals(id1.hashCode(), id2.hashCode());
    }

    @Test
    void hashmapShouldFindValueByEqualSampleId() {
        SampleId id1 = new SampleId("Iris", 15);
        SampleId id2 = new SampleId("Iris", 15);

        Map<SampleId, String> registry = new HashMap<>();

        registry.put(id1, "Sample data");

        assertEquals("Sample data", registry.get(id2));
    }

}