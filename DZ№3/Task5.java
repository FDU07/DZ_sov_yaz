import java.util.Scanner;

public class Lab2Simple {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                runCalculation(scanner);
            } else if (choice == 2) {
                printProgramInfo();
            } else if (choice == 3) {
                printDeveloperInfo();
            } else if (choice == 4) {
                isRunning = false;
            } else {
                System.out.println("Ошибка: выберите число от 1 до 4.");
            }
        }

        scanner.close();
        System.out.println("Работа программы завершена.");
    }

    private static void printMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.print("Ваш выбор: ");
    }

    private static void runCalculation(Scanner scanner) {
        System.out.println("\nРасчёт площади треугольника по формуле Герона.");

        double a = readPositiveDouble(scanner, "Введите сторону a: ");
        double b = readPositiveDouble(scanner, "Введите сторону b: ");
        double c = readPositiveDouble(scanner, "Введите сторону c: ");

        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Ошибка: треугольник с такими сторонами не существует.");
            return;
        }

        double p = (a + b + c) / 2.0;
        double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));

        System.out.printf("Полупериметр: %.2f%n", p);
        System.out.printf("Площадь треугольника: %.4f%n", area);
    }

    private static double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            double value = scanner.nextDouble();
            scanner.nextLine();

            if (value > 0) {
                return value;
            }
            System.out.println("Ошибка: число должно быть больше 0. Повторите ввод.");
        }
    }

    private static void printProgramInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Программа вычисляет площадь треугольника по трём сторонам (формула Герона).");
    }

    private static void printDeveloperInfo() {
        System.out.println("\n--- Информация о разработчике ---");
        System.out.println("Разработчик: студент (укажите свои ФИО и группу).");
    }
}
