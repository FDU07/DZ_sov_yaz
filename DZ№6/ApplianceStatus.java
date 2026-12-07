public enum ApplianceStatus {
    STANDBY("В режиме ожидания"),
    RUNNING("В работе"),
    MAINTENANCE("На обслуживании"),
    OUT_OF_SERVICE("Выведен из эксплуатации");

    private final String description;

    ApplianceStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public boolean canOperate() {
        return switch (this) {
            case STANDBY, RUNNING -> true;
            case MAINTENANCE, OUT_OF_SERVICE -> false;
        };
    }
}
