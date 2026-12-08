package ru.urfu.appliances.app;

import java.nio.file.Path;
import java.util.List;
import ru.urfu.appliances.model.ApplianceItem;
import ru.urfu.appliances.service.ApplianceStorage;

public class Main {
    public static void main(String[] args) {
        ApplianceStorage storage = new ApplianceStorage(Path.of("data", "appliances.json"));

        List<ApplianceItem> appliances = storage.loadAppliances();
        System.out.println("Загружено приборов из файла: " + appliances.size());
        for (ApplianceItem item : appliances) {
            System.out.println(" - " + item.code() + ": " + item.title() + " (" + item.powerWatts() + " Вт)");
        }

        int nextNumber = appliances.size() + 1;
        ApplianceItem newItem = new ApplianceItem("APP-" + nextNumber, "Микроволновая печь", 1200.0);
        appliances.add(newItem);
        storage.saveAppliances(appliances);

        System.out.println("Добавлен и сохранён новый прибор: " + newItem.title());
        System.out.println("Всего приборов после сохранения: " + appliances.size());
    }
}
