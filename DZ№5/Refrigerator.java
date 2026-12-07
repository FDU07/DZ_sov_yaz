public class Refrigerator extends Appliance {
    private final boolean hasNoFrost;

    public Refrigerator(String brand, double powerWatts, boolean hasNoFrost) {
        super(brand, powerWatts);
        this.hasNoFrost = hasNoFrost;
    }

    public boolean isHasNoFrost() {
        return hasNoFrost;
    }

    @Override
    public String getOperationInfo() {
        return "Охлаждение активно (NoFrost: " + (hasNoFrost ? "да" : "нет") + "), потребление " + getPowerWatts() + " Вт.";
    }
}
