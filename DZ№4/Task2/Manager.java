public class Manager extends Employer {
    private int managedProjectsCount;

    public Manager(String fullName, double salary, int hireYear, String education, int managedProjectsCount) {
        super(fullName, salary, hireYear, education);
        this.managedProjectsCount = managedProjectsCount;
    }

    @Override
    public double calculateBonus() {
        return super.calculateBonus() + (managedProjectsCount * 1000);
    }
}
