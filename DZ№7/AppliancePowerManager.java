package ru.urfu.appliances.service;

import ru.urfu.appliances.exception.ApplianceFaultException;
import ru.urfu.appliances.exception.PowerOverloadException;

public class AppliancePowerManager {
    private final double maxPowerWatts;
    private double activePowerWatts;

    public AppliancePowerManager(double maxPowerWatts) {
        if (maxPowerWatts <= 0) {
            throw new IllegalArgumentException("Максимальная мощность сети должна быть больше нуля");
        }
        this.maxPowerWatts = maxPowerWatts;
    }

    public void startAppliance(String applianceName, double powerWatts, boolean readyToRun)
            throws ApplianceFaultException {
        if (applianceName == null || applianceName.isBlank()) {
            throw new IllegalArgumentException("Название прибора не может быть пустым");
        }
        if (powerWatts <= 0) {
            throw new IllegalArgumentException("Мощность прибора должна быть больше нуля");
        }
        if (!readyToRun) {
            throw new ApplianceFaultException(
                    "Не удалось запустить '" + applianceName.trim() + "': прибор требует обслуживания или не готов");
        }
        if (activePowerWatts + powerWatts > maxPowerWatts) {
            throw new PowerOverloadException(
                    "Перегрузка сети: лимит " + maxPowerWatts + " Вт, при включении '"
                            + applianceName.trim() + "' будет " + (activePowerWatts + powerWatts) + " Вт");
        }
        activePowerWatts += powerWatts;
    }

    public double getActivePowerWatts() {
        return activePowerWatts;
    }
}
