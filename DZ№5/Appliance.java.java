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
}
