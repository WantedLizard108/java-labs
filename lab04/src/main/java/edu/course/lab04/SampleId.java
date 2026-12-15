package edu.course.lab04;

import java.util.Objects;

public class SampleId {

    private final String datasetName;
    private final int observationNumber;

    public SampleId(String datasetName, int observationNumber) {
        this.datasetName = datasetName;
        this.observationNumber = observationNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        SampleId sampleId = (SampleId) obj;

        return observationNumber == sampleId.observationNumber
                && datasetName.equals(sampleId.datasetName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datasetName, observationNumber);
    }
}


