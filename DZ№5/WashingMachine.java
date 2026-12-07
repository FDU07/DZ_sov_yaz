public class WashingMachine extends Appliance {
    private final int maxLoadKg;

    public WashingMachine(String brand, double powerWatts, int maxLoadKg) {
        super(brand, powerWatts);
        if (maxLoadKg <= 0) {
            throw new IllegalArgumentException("Максимальная загрузка должна быть положительной");
        }
        this.maxLoadKg = maxLoadKg;
    }

    public int getMaxLoadKg() {
        return maxLoadKg;
    }

    @Override
    public String getOperationInfo() {
        return "Стирка активна (загрузка до " + maxLoadKg + " кг), потребление " + getPowerWatts() + " Вт.";
    }
}
