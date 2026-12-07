import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public abstract class Appliance implements Comparable<Appliance> {
    private final String brand;
    private final double powerWatts;

    protected Appliance(String brand, double powerWatts) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Бренд не может быть пустым");
        }
        if (powerWatts <= 0) {
            throw new IllegalArgumentException("Мощность должна быть больше нуля");
        }
        this.brand = brand.trim();
        this.powerWatts = powerWatts;
    }

    public String getBrand() {
        return brand;
    }

    public double getPowerWatts() {
        return powerWatts;
    }

    public abstract String getOperationInfo();

    @Override
    public int compareTo(Appliance other) {
        int byPower = Double.compare(this.powerWatts, other.powerWatts);
        return byPower != 0 ? byPower : this.brand.compareToIgnoreCase(other.brand);
    }

    @Override
    public String toString() {
        return brand + " (" + powerWatts + " Вт)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Appliance appliance = (Appliance) o;
        return Double.compare(appliance.powerWatts, powerWatts) == 0
                && Objects.equals(brand, appliance.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, powerWatts);
    }

    public static void main(String[] args) {
        List<Appliance> appliances = new ArrayList<>();
        appliances.add(new WashingMachine("Bosch", 2000, 8));
        appliances.add(new Refrigerator("Samsung", 300, true));
        appliances.add(new WashingMachine("LG", 1850, 7));

        Collections.sort(appliances);

        for (Appliance app : appliances) {
            System.out.println(app);
            System.out.println("  -> " + app.getOperationInfo());
        }
    }
}

class WashingMachine extends Appliance {
    private final int maxLoadKg;

    public WashingMachine(String brand, double powerWatts, int maxLoadKg) {
        super(brand, powerWatts);
        if (maxLoadKg <= 0) {
            throw new IllegalArgumentException("Максимальная загрузка должна быть положительной");
        }
        this.maxLoadKg = maxLoadKg;
    }

    @Override
    public String getOperationInfo() {
        return "Стирка активна (загрузка до " + maxLoadKg + " кг), потребление " + getPowerWatts() + " Вт.";
    }
}

class Refrigerator extends Appliance {
    private final boolean hasNoFrost;

    public Refrigerator(String brand, double powerWatts, boolean hasNoFrost) {
        super(brand, powerWatts);
        this.hasNoFrost = hasNoFrost;
    }

    @Override
    public String getOperationInfo() {
        return "Охлаждение активно (NoFrost: " + (hasNoFrost ? "да" : "нет") + "), потребление " + getPowerWatts() + " Вт.";
    }
}
