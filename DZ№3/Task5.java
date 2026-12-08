import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            System.out.println("1. Выполнить расчет");
            System.out.println("2. Выход");
            int choice = scanner.nextInt();
            
            if (choice == 1) {
                try {
                    double[] params = inputParameters(scanner);
                    validateParameters(params);
                    double[] results = calculate(params);
                    outputResults(results);
                } catch (Exception e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            } else if (choice == 2) {
                running = false;
            }
        }
        scanner.close();
    }
    
    public static double[] inputParameters(Scanner scanner) {
        System.out.print("Введите значение X: ");
        double x = scanner.nextDouble();
        System.out.print("Введите значение N: ");
        double n = scanner.nextDouble();
        return new double[]{x, n};
    }
    
    public static void validateParameters(double[] params) {
        if (params[1] <= 0) {
            throw new IllegalArgumentException("N должно быть больше 0");
        }
    }
    
    public static double[] calculate(double[] params) {
        double x = params[0];
        double n = params[1];
        double res = Math.sin(x);
        return new double[]{x, n, res};
    }
    
    public static void outputResults(double[] results) {
        System.out.println("Результат расчета: " + results[2]);
    }
}
