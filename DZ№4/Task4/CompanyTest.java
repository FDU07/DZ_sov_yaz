// Задание 4
public class CompanyTest {
    public static void main(String[] args) {
        Employer[] employers = {
            new Developer("Алексей Петров", 150000, 2020, "Высшее", "Java"),
            new Developer("Иван Смирнов", 180000, 2019, "Высшее", "Python"),
            new Teacher("Мария Иванова", 70000, 2015, "Высшее", "Математика"),
            new Teacher("Ольга Кузнецова", 75000, 2017, "Высшее", "Физика"),
            new Manager("Сергей Васильев", 200000, 2018, "Высшее", 5),
            new Manager("Анна Соколова", 220000, 2016, "Высшее", 8)
        };

        double totalBonus = 0;
        for (Employer emp : employers) {
            System.out.println(emp.toString());
            System.out.println("Бонус: " + emp.calculateBonus());
            totalBonus += emp.calculateBonus();
        }
        System.out.println("Общая сумма бонусов по компании: " + totalBonus);
    }
}
