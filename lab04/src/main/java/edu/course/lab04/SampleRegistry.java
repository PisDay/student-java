package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;


public final class SampleRegistry {

    private final Map<SampleId, DataSample> storage = new HashMap<>();

    
    public DataSample put(SampleId key, DataSample value) {
        Objects.requireNonNull(key, "key must not be null");
        Objects.requireNonNull(value, "value must not be null");
        return storage.put(key, value);
    }

    
    public Optional<DataSample> get(SampleId key) {
        Objects.requireNonNull(key, "key must not be null");
        return Optional.ofNullable(storage.get(key));
    }

    
    public DataSample remove(SampleId key) {
        Objects.requireNonNull(key, "key must not be null");
        return storage.remove(key);
    }

    
    public boolean containsKey(SampleId key) {
        Objects.requireNonNull(key, "key must not be null");
        return storage.containsKey(key);
    }

    
    public int size() {
        return storage.size();
    }

    
    public boolean isEmpty() {
        return storage.isEmpty();
    }
}