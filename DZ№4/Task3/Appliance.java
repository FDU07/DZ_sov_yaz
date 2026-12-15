import java.util.Objects;

public class Appliance {
    private String brand;
    private double powerWatts;

    public Appliance(String brand, double powerWatts) {
        setBrand(brand);
        setPowerWatts(powerWatts);
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Бренд не может быть пустым");
        }
        this.brand = brand.trim();
    }

    public double getPowerWatts() {
        return powerWatts;
    }

    public void setPowerWatts(double powerWatts) {
        if (powerWatts <= 0) {
            throw new IllegalArgumentException("Мощность должна быть больше 0");
        }
        this.powerWatts = powerWatts;
    }

    public String getOperationInfo() {
        return "Устройство " + brand + " (" + powerWatts + " Вт)";
    }

    @Override
    public String toString() {
        return "Бренд: " + brand + ", Мощность: " + powerWatts + " Вт";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Appliance other = (Appliance) o;
        return Double.compare(other.powerWatts, powerWatts) == 0 &&
                Objects.equals(brand, other.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, powerWatts);
    }

    public static void main(String[] args) {
        Appliance single = new WashingMachine("Bosch", 2000, 8);
        System.out.println("Одиночный объект: " + single.getOperationInfo());

        Appliance[] appliances = {
            new WashingMachine("Bosch", 2000, 8),
            new Refrigerator("Samsung", 300, true)
        };

        System.out.println("\n--- Цикл по массиву ---");
        for (Appliance app : appliances) {
            System.out.println(app);
            System.out.println(app.getOperationInfo());
        }

        Appliance wm1 = new WashingMachine("Bosch", 2000, 8);
        Appliance wm2 = new WashingMachine("Bosch", 2000, 8);
        Appliance wm3 = new WashingMachine("Bosch", 2000, 6);

        System.out.println("\n--- Проверка equals и hashCode ---");
        System.out.println("wm1: " + wm1);
        System.out.println("wm1.equals(wm2): " + wm1.equals(wm2));
        System.out.println("wm1.equals(wm3): " + wm1.equals(wm3));
        System.out.println("hashCode wm1 == wm2: " + (wm1.hashCode() == wm2.hashCode()));
        System.out.println("hashCode wm1 == wm3: " + (wm1.hashCode() == wm3.hashCode()));
    }
}
