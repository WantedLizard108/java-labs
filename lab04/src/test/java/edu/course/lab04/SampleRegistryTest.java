package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SampleRegistryTest {

    @Test
    void shouldAddAndGetSample() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id = new SampleId("Iris", 15);
        DataSample sample = new DataSample(
                "Setosa",
                new double[]{5.1, 3.5}
        );

        registry.add(id, sample);

        assertEquals(sample, registry.get(id));
    }

    @Test
    void shouldFindSampleByEqualId() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id1 = new SampleId("Iris", 15);
        SampleId id2 = new SampleId("Iris", 15);

        DataSample sample = new DataSample(
                "Setosa",
                new double[]{5.1, 3.5}
        );

        registry.add(id1, sample);

        assertEquals(sample, registry.get(id2));
    }

    @Test
    void shouldCheckIfSampleExists() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id = new SampleId("Iris", 15);
        DataSample sample = new DataSample(
                "Setosa",
                new double[]{5.1, 3.5}
        );

        registry.add(id, sample);

        assertTrue(registry.contains(id));
        assertFalse(registry.contains(new SampleId("Iris", 16)));
    }

    @Test
    void shouldRemoveSample() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id = new SampleId("Iris", 15);
        DataSample sample = new DataSample(
                "Setosa",
                new double[]{5.1, 3.5}
        );

        registry.add(id, sample);
        registry.remove(id);

        assertFalse(registry.contains(id));
        assertNull(registry.get(id));
    }

    @Test
    void shouldReturnCorrectSize() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id1 = new SampleId("Iris", 15);
        SampleId id2 = new SampleId("Iris", 16);

        DataSample sample1 = new DataSample("Setosa", new double[]{5.1, 3.5});
        DataSample sample2 = new DataSample("Versicolor", new double[]{6.2, 2.9});

        assertEquals(0, registry.size());

        registry.add(id1, sample1);
        registry.add(id2, sample2);

        assertEquals(2, registry.size());

        registry.remove(id1);

        assertEquals(1, registry.size());
    }
}