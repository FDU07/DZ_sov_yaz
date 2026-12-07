package ru.urfu.appliances.model;

public record ApplianceItem(String code, String title, double powerWatts) {
    public ApplianceItem {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Код прибора не может быть пустым");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название прибора не может быть пустым");
        }
        if (powerWatts <= 0) {
            throw new IllegalArgumentException("Мощность должна быть больше нуля");
        }
        code = code.trim();
        title = title.trim();
    }
}
