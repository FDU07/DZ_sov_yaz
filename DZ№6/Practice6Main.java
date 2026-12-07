public class Practice6Main {
    public static void main(String[] args) {
        ApplianceRegistry registry = new ApplianceRegistry();

        WarrantyInfo w1 = new WarrantyInfo("Bosch Serie 6", "SN-101", 24);
        WarrantyInfo w2 = new WarrantyInfo("Samsung RB37", "SN-102", 36);
        WarrantyInfo w3 = w1.renewMonths(12);

        registry.registerWarranty(w1, ApplianceStatus.RUNNING);
        registry.registerWarranty(w2, ApplianceStatus.MAINTENANCE);
        registry.registerWarranty(w3, ApplianceStatus.OUT_OF_SERVICE);

        System.out.println("Отсортированные гарантии:");
        for (WarrantyInfo info : registry.getSortedByWarrantyMonths()) {
            System.out.println(" - " + info);
        }
    }
}
