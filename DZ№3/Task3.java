import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }
        
        int[] b = new int[n];
        int idx = 0;
        
        for (int i = 0; i < n; i += 2) {
            b[idx++] = a[i];
        }
        for (int i = 1; i < n; i += 2) {
            b[idx++] = a[i];
        }
        
        for (int i = 0; i < n; i++) {
            System.out.print(b[i] + " ");
        }
        scanner.close();
    }
}
