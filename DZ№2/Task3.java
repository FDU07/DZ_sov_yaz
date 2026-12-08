import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double eps = scanner.nextDouble();
        
        double aPrevPrev = 1.0;
        double aPrev = 2.0;
        int k = 2;
        double aCurr;
        
        while (true) {
            k++;
            aCurr = (aPrevPrev + 2 * aPrev) / 3.0;
            if (Math.abs(aCurr - aPrev) < eps) {
                break;
            }
            aPrevPrev = aPrev;
            aPrev = aCurr;
        }
        
        System.out.println("K = " + k);
        System.out.println("A(K-1) = " + aPrev);
        System.out.println("A(K) = " + aCurr);
        scanner.close();
    }
}
