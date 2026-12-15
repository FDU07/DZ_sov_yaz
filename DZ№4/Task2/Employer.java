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

    public static void main(String[] args) {
        Employer[] staff = {
            new Developer("Алексей Смирнов", 150000, 2021, "Высшее", "Java"),
            new Teacher("Мария Соколова", 80000, 2018, "Высшее педагогическое", "Математика"),
            new Manager("Дмитрий Волков", 130000, 2019, "Высшее", 3)
        };

        for (Employer emp : staff) {
            System.out.println(emp.getInfo());
            System.out.println("Стаж: " + emp.calculateExperience(2026) + " лет, Премия: " + emp.calculateBonus());
        }
    }
}
