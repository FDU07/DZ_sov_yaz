import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Practice5Main {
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
