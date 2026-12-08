import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n <= 1) {
            System.out.println(0);
            return;
        }
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        int count = 0;
        int i = 0;
        while (i < n - 1) {
            if (arr[i + 1] > arr[i]) {
                count++;
                while (i < n - 1 && arr[i + 1] > arr[i]) {
                    i++;
                }
            } else {
                i++;
            }
        }
        System.out.println(count);
        scanner.close();
    }
}
