public class Developer extends Employer {
    private String programmingLanguage;

    public Developer(String fullName, double salary, int hireYear, String education, String programmingLanguage) {
        super(fullName, salary, hireYear, education);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public double calculateBonus() {
        return super.calculateBonus() * 1.5;
    }
}
