import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        int Array[] = new int[N];
        if (N > 0) {
            for (int i = 0; i < N; i++) {
                Array[i] = scanner.nextInt();
            }
            scanner.close();
        }
        if (N % 2 != 0) {
            for (int i = 0; i < N; i++) {
                System.out.println(Array[i]);
            }
        } else {
            for (int i = Array.length - 1; i >= 0; i--) {
                System.out.println(Array[i]);
            }
        }
    }
}
