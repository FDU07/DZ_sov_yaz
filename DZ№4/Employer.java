import java.util.Objects;

public class Employer {
    private String fullName;
    private double salary;
    private int hireYear;
    private String education;

    public Employer(String fullName, double salary, int hireYear, String education) {
        this.fullName = fullName;
        this.salary = salary;
        this.hireYear = hireYear;
        this.education = education;
    }

    public String getInfo() {
        return "ФИО: " + fullName + ", Зарплата: " + salary + ", Год: " + hireYear + ", Образование: " + education;
    }

    public int calculateExperience(int currentYear) {
        return currentYear - hireYear;
    }

    public double calculateBonus() {
        return salary * 0.1;
    }

    @Override
    public String toString() {
        return getInfo();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employer employer = (Employer) o;
        return Double.compare(employer.salary, salary) == 0 &&
                hireYear == employer.hireYear &&
                Objects.equals(fullName, employer.fullName) &&
                Objects.equals(education, employer.education);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, salary, hireYear, education);
    }
}

class Developer extends Employer {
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

class Teacher extends Employer {
    private String subject;

    public Teacher(String fullName, double salary, int hireYear, String education, String subject) {
        super(fullName, salary, hireYear, education);
        this.subject = subject;
    }
}

class Manager extends Employer {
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
