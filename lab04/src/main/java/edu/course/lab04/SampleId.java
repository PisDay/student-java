package edu.course.lab04;

import java.util.Objects;


public final class SampleId {

    private final String dataset;
    private final int number;

    public SampleId(String dataset, int number) {
        this.dataset = Objects.requireNonNull(dataset, "dataset must not be null");
        this.number = number;
    }

    public String getDataset() {
        return dataset;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SampleId other = (SampleId) o;
        return number == other.number && dataset.equals(other.dataset);
    }

    @Override
    public int hashCode() {
        // Оба значимых поля участвуют в hashCode — согласовано с equals
        return Objects.hash(dataset, number);
    }

    @Override
    public String toString() {
        return "SampleId{dataset='" + dataset + "', number=" + number + "}";
    }
}
