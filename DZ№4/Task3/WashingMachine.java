import java.util.Objects;

public class WashingMachine extends Appliance {
    private int maxLoadKg;

    public WashingMachine(String brand, double powerWatts, int maxLoadKg) {
        super(brand, powerWatts);
        setMaxLoadKg(maxLoadKg);
    }

    public int getMaxLoadKg() {
        return maxLoadKg;
    }

    public void setMaxLoadKg(int maxLoadKg) {
        if (maxLoadKg <= 0) {
            throw new IllegalArgumentException("Загрузка должна быть больше 0");
        }
        this.maxLoadKg = maxLoadKg;
    }

    @Override
    public String getOperationInfo() {
        return super.getOperationInfo() + " — стирка, загрузка до " + maxLoadKg + " кг.";
    }

    @Override
    public String toString() {
        return super.toString() + ", Загрузка: " + maxLoadKg + " кг";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        WashingMachine other = (WashingMachine) o;
        return maxLoadKg == other.maxLoadKg;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), maxLoadKg);
    }
}
