package edu.course.lab04;

import java.util.Objects;


public final class DataSample {

    private final String id;
    private final String label;
    private final double value;

    public DataSample(String id, String label, double value) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.label = Objects.requireNonNull(label, "label must not be null");
        this.value = value;
    }

    public String getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public double getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DataSample that = (DataSample) o;
        return Double.compare(that.value, value) == 0
                && id.equals(that.id)
                && label.equals(that.label);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, label, value);
    }

    @Override
    public String toString() {
        return "DataSample{id='" + id + "', label='" + label + "', value=" + value + "}";
    }
}