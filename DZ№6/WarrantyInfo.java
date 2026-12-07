public record WarrantyInfo(String model, String serialNumber, int warrantyMonths) implements Comparable<WarrantyInfo> {
    public WarrantyInfo {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Модель не может быть пустой");
        }
        if (serialNumber == null || serialNumber.isBlank()) {
            throw new IllegalArgumentException("Серийный номер не может быть пустым");
        }
        if (warrantyMonths < 0) {
            throw new IllegalArgumentException("Срок гарантии не может быть отрицательным");
        }
        model = model.trim();
        serialNumber = serialNumber.trim();
    }

    public WarrantyInfo renewMonths(int extraMonths) {
        if (extraMonths <= 0) {
            throw new IllegalArgumentException("Количество добавляемых месяцев должно быть положительным");
        }
        return new WarrantyInfo(model, serialNumber, warrantyMonths + extraMonths);
    }

    @Override
    public int compareTo(WarrantyInfo other) {
        int byMonths = Integer.compare(this.warrantyMonths, other.warrantyMonths);
        return byMonths != 0 ? byMonths : this.serialNumber.compareTo(other.serialNumber);
    }
}
