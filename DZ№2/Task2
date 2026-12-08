import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double x = scanner.nextDouble();
        int n = scanner.nextInt();
        
        double sum = 1.0;
        double term = 1.0;
        
        for (int i = 1; i <= n; i++) {
            term *= -1.0 * x * x / ((2 * i - 1) * (2 * i));
            sum += term;
        }
        
        System.out.println("Результат: " + sum);
        scanner.close();
    }
}
