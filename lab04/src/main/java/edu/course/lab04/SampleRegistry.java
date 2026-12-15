package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

public class SampleRegistry {

    private final Map<SampleId, DataSample> samples = new HashMap<>();

    public void add(SampleId id, DataSample sample) {
        samples.put(id, sample);
    }

    public DataSample get(SampleId id) {
        return samples.get(id);
    }

    public boolean contains(SampleId id) {
        return samples.containsKey(id);
    }

    public void remove(SampleId id) {
        samples.remove(id);
    }

    public int size() {
        return samples.size();
    }
}
