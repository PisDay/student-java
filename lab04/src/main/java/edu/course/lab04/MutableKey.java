package edu.course.lab04;

import java.util.Objects;

public class MutableKey {

    private String name;
    private int number;

    public MutableKey(String name, int number) {
        this.name = Objects.requireNonNull(name);
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MutableKey that = (MutableKey) o;
        return number == that.number && name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, number);
    }
}
