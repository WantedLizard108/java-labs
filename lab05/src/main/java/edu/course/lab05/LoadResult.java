
package edu.course.lab05;

import java.util.List;

public final class LoadResult {

    private final List<SampleRecord> records;
    private final List<ValidationError> errors;

    public LoadResult(
            List<SampleRecord> records,
            List<ValidationError> errors
    ) {
        this.records = List.copyOf(records);
        this.errors = List.copyOf(errors);
    }

    public List<SampleRecord> getRecords() {
        return records;
    }

    public List<ValidationError> getErrors() {
        return errors;
    }
}
