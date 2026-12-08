package ru.urfu.appliances.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import ru.urfu.appliances.model.ApplianceItem;

public class ApplianceStorage {
    private final Path jsonFile;
    private final ObjectMapper objectMapper;

    public ApplianceStorage(Path jsonFile) {
        this.jsonFile = jsonFile;
        this.objectMapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    }

    public List<ApplianceItem> loadAppliances() {
        if (!Files.exists(jsonFile)) {
            return new ArrayList<>();
        }
        try {
            List<ApplianceItem> items = objectMapper.readValue(jsonFile.toFile(), new TypeReference<>() {});
            return items != null ? new ArrayList<>(items) : new ArrayList<>();
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось прочитать данные из " + jsonFile, e);
        }
    }

    public void saveAppliances(List<ApplianceItem> appliances) {
        try {
            Path parentDir = jsonFile.getParent();
            if (parentDir != null && !Files.exists(parentDir)) {
                Files.createDirectories(parentDir);
            }
            objectMapper.writeValue(jsonFile.toFile(), appliances);
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось сохранить данные в " + jsonFile, e);
        }
    }
}
