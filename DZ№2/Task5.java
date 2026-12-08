import java.util.Locale;
import java.util.Scanner;

public class Lab2InfoTaskSimple {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        runMenu(scanner);

        scanner.close();
        System.out.println("Работа программы завершена.");
    }

    private static void runMenu(Scanner scanner) {
        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            System.out.print("Выберите пункт (1-4) или введите 'exit' для выхода: ");

            if (scanner.hasNextInt()) {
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
                    System.out.println("Ошибка: выберите число от 1 до 4.\n");
                }
            } else {
                String text = scanner.nextLine().trim();
                if (text.equalsIgnoreCase("exit")) {
                    isRunning = false;
                } else {
                    System.out.println("Ошибка ввода: введите число от 1 до 4 или 'exit'.\n");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
    }

    private static void runCalculation(Scanner scanner) {
        System.out.println("\nРасчёт площади треугольника по формуле Герона.");
        System.out.println("Введите 'exit', если хотите вернуться в меню.");

        while (true) {
            Double a = readPositiveDouble(scanner, "Введите сторону a: ");
            if (a == null) return;

            Double b = readPositiveDouble(scanner, "Введите сторону b: ");
            if (b == null) return;

            Double c = readPositiveDouble(scanner, "Введите сторону c: ");
            if (c == null) return;

            if (a + b <= c || a + c <= b || b + c <= a) {
                System.out.println("Ошибка: треугольник с такими сторонами не существует. Повторите ввод.\n");
                continue;
            }

            double p = calculateSemiPerimeter(a, b, c);
            double area = calculateArea(a, b, c, p);

            System.out.printf("Полупериметр: %.2f%n", p);
            System.out.printf("Площадь треугольника: %.4f%n", area);
            return;
        }
    }

    private static Double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);

            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();

                if (value > 0) {
                    return value;
                } else {
                    System.out.println("Ошибка: число должно быть больше 0. Повторите ввод.");
                }
            } else {
                String input = scanner.nextLine().trim();
                if (input.equalsIgnoreCase("exit")) {
                    return null;
                }
                System.out.println("Ошибка: введите корректное число или 'exit'.");
            }
        }
    }

    private static double calculateSemiPerimeter(double a, double b, double c) {
        return (a + b + c) / 2.0;
    }

    private static double calculateArea(double a, double b, double c, double p) {
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    private static void printProgramInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Программа вычисляет площадь треугольника по трём сторонам (формула Герона).");
        System.out.println("Доработана для 2-й практической работы: добавлено меню, проверка ввода и методы.");
    }

    private static void printDeveloperInfo() {
        System.out.println("\n--- Информация о разработчике ---");
        System.out.println("Разработчик: студент (укажите свои ФИО и группу).");
    }
}
