import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        while (scanner.hasNextInt()) {
            int current = scanner.nextInt();
            if (current < min1) {
                min2 = min1;
                min1 = current;
            } else if (current < min2 && current != min1) {
                min2 = current;
            }
        }
        System.out.println(min2);
    }
}