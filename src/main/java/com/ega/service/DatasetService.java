package com.ega.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class DatasetService {

    private final List<Map<String, String>> datasets = List.of(
        Map.of("id","DS001","name","EGAD00001000001","type","genomic","status","available"),
        Map.of("id","DS002","name","EGAD00001000002","type","phenotypic","status","available"),
        Map.of("id","DS003","name","EGAD00001000003","type","genomic","status","archived")
    );

    public List<Map<String, String>> getAllDatasets() {
        return datasets;
    }

    public Map<String, String> getDataset(String id) {
        return datasets.stream()
            .filter(d -> d.get("id").equals(id))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Dataset not found: " + id));
    }
}
