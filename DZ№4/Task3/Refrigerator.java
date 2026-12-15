import java.util.Objects;

public class Refrigerator extends Appliance {
    private boolean hasNoFrost;

    public Refrigerator(String brand, double powerWatts, boolean hasNoFrost) {
        super(brand, powerWatts);
        setHasNoFrost(hasNoFrost);
    }

    public boolean isHasNoFrost() {
        return hasNoFrost;
    }

    public void setHasNoFrost(boolean hasNoFrost) {
        this.hasNoFrost = hasNoFrost;
    }

    @Override
    public String getOperationInfo() {
        return super.getOperationInfo() + " — охлаждение, NoFrost: " + hasNoFrost;
    }

    @Override
    public String toString() {
        return super.toString() + ", NoFrost: " + hasNoFrost;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Refrigerator other = (Refrigerator) o;
        return hasNoFrost == other.hasNoFrost;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), hasNoFrost);
    }
}
