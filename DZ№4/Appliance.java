import java.util.Objects;

public class Appliance {
    private String brand;
    private double powerWatts;

    public Appliance(String brand, double powerWatts) {
        this.brand = brand;
        this.powerWatts = powerWatts;
    }

    public String getOperationInfo() {
        return "Устройство " + brand + " потребляет " + powerWatts + " Вт.";
    }

    @Override
    public String toString() {
        return "Бренд: " + brand + ", Мощность: " + powerWatts + "Вт";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Appliance appliance = (Appliance) o;
        return Double.compare(appliance.powerWatts, powerWatts) == 0 && Objects.equals(brand, appliance.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, powerWatts);
    }

    public static void main(String[] args) {
        Appliance[] array = {
            new WashingMachine("Bosch", 2000, 8),
            new Refrigerator("Samsung", 300, true)
        };

        for (Appliance app : array) {
            System.out.println(app.toString());
            System.out.println(app.getOperationInfo());
        }
    }
}

class WashingMachine extends Appliance {
    private int maxLoadKg;

    public WashingMachine(String brand, double powerWatts, int maxLoadKg) {
        super(brand, powerWatts);
        this.maxLoadKg = maxLoadKg;
    }

    @Override
    public String getOperationInfo() {
        return super.getOperationInfo() + " Режим стирки активирован (Загрузка: " + maxLoadKg + " кг).";
    }
}

class Refrigerator extends Appliance {
    private boolean hasNoFrost;

    public Refrigerator(String brand, double powerWatts, boolean hasNoFrost) {
        super(brand, powerWatts);
        this.hasNoFrost = hasNoFrost;
    }

    @Override
    public String getOperationInfo() {
        return super.getOperationInfo() + " Охлаждение продуктов работает. NoFrost: " + hasNoFrost;
    }
}
