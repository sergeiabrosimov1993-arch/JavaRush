import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int max = Integer.MIN_VALUE;
        while (scanner.hasNextInt()) {
            int current = scanner.nextInt();
            if (current % 2 == 0 && current > max) {
                max = current;
            }
        }
        System.out.println(max);
    }
}