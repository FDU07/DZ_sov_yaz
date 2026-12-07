package ru.urfu.appliances.app;

import ru.urfu.appliances.exception.ApplianceFaultException;
import ru.urfu.appliances.exception.PowerOverloadException;
import ru.urfu.appliances.service.AppliancePowerManager;

public class Main {
    public static void main(String[] args) {
        AppliancePowerManager powerManager = new AppliancePowerManager(2500.0);

        // 1. Обычный запуск
        try {
            powerManager.startAppliance("Стиральная машина", 1800.0, true);
            System.out.println("Успешный запуск. Текущая нагрузка: " + powerManager.getActivePowerWatts() + " Вт");
        } catch (ApplianceFaultException | PowerOverloadException | IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // 2. Проверяемое исключение (прибор не готов к работе)
        try {
            powerManager.startAppliance("Холодильник", 300.0, false);
        } catch (ApplianceFaultException e) {
            System.out.println("Обработано проверяемое исключение: " + e.getMessage());
        }

        // 3. Непроверяемое исключение (превышение лимита мощности сети)
        try {
            powerManager.startAppliance("Сушильная машина", 1200.0, true);
        } catch (PowerOverloadException e) {
            System.out.println("Обработано непроверяемое исключение: " + e.getMessage());
        }

        // 4. Стандартные исключения (некорректный аргумент и ошибка парсинга числа)
        try {
            powerManager.startAppliance("", 500.0, true);
        } catch (IllegalArgumentException e) {
            System.out.println("Обработан IllegalArgumentException: " + e.getMessage());
        }

        try {
            int count = Integer.parseInt("12a");
            System.out.println("Количество: " + count);
        } catch (NumberFormatException e) {
            System.out.println("Обработан NumberFormatException: введено нецелое число");
        }
    }
}
