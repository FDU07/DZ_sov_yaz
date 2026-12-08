import java.util.Scanner;

public class Lab3Simple {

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

        double[] sides = inputSides(scanner);

        if (!validateSides(sides)) {
            return;
        }

        double[] results = calculate(sides);
        printResults(results);
    }

    private static double[] inputSides(Scanner scanner) {
        double[] sides = new double[3];

        for (int i = 0; i < 3; i++) {
            sides[i] = readPositiveDouble(scanner, "Введите сторону " + (char) ('a' + i) + ": ");
        }
        return sides;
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

    private static boolean validateSides(double[] sides) {
        double a = sides[0];
        double b = sides[1];
        double c = sides[2];

        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Ошибка: треугольник с такими сторонами не существует.");
            return false;
        }
        return true;
    }

    private static double[] calculate(double[] sides) {
        double a = sides[0];
        double b = sides[1];
        double c = sides[2];

        double p = (a + b + c) / 2.0;
        double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));

        return new double[]{p, area};
    }

    private static void printResults(double[] results) {
        System.out.printf("Полупериметр: %.2f%n", results[0]);
        System.out.printf("Площадь треугольника: %.4f%n", results[1]);
    }

    private static void printProgramInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Программа вычисляет площадь треугольника по трём сторонам (формула Герона).");
        System.out.println("Лабораторная работа №3: параметры передаются между методами через массивы.");
    }

    private static void printDeveloperInfo() {
        System.out.println("\n--- Информация о разработчике ---");
        System.out.println("Разработчик: студент (укажите свои ФИО и группу).");
    }
}
