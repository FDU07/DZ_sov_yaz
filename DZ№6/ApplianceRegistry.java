import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ApplianceRegistry {
    private final List<WarrantyInfo> warranties = new ArrayList<>();

    public void registerWarranty(WarrantyInfo warranty, ApplianceStatus status) {
        if (!status.canOperate() && status == ApplianceStatus.OUT_OF_SERVICE) {
            System.out.println("Внимание: прибор '" + warranty.model() + "' выведен из эксплуатации ("
                    + status.getDescription() + ").");
        }
        warranties.add(warranty);
    }

    public List<WarrantyInfo> getSortedByWarrantyMonths() {
        List<WarrantyInfo> sorted = new ArrayList<>(warranties);
        Collections.sort(sorted);
        return sorted;
    }
}
