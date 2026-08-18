package com.ega.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class DatasetServiceTest {

    private DatasetService service;

    @BeforeEach
    void setUp() {
        service = new DatasetService();
    }

    @Test
    void getAllDatasets_returnsThreeDatasets() {
        List<Map<String, String>> datasets = service.getAllDatasets();
        assertEquals(3, datasets.size());
    }

    @Test
    void getAllDatasets_containsGenomicType() {
        List<Map<String, String>> datasets = service.getAllDatasets();
        assertTrue(datasets.stream().anyMatch(d -> "genomic".equals(d.get("type"))));
    }

    @Test
    void getDataset_withValidId_returnsDataset() {
        Map<String, String> dataset = service.getDataset("DS001");
        assertNotNull(dataset);
        assertEquals("DS001", dataset.get("id"));
    }

    @Test
    void getDataset_withValidId_hasCorrectName() {
        Map<String, String> dataset = service.getDataset("DS001");
        assertEquals("EGAD00001000001", dataset.get("name"));
    }

    @Test
    void getDataset_withInvalidId_throwsRuntimeException() {
        assertThrows(RuntimeException.class, () -> service.getDataset("INVALID"));
    }

    @Test
    void getAllDatasets_containsPhenotypicType() {
        List<Map<String, String>> datasets = service.getAllDatasets();
        assertTrue(datasets.stream().anyMatch(d -> "phenotypic".equals(d.get("type"))));
    }
}
