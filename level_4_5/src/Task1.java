import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            System.out.println(Integer.MAX_VALUE);
            return;
        }
        int min = scanner.nextInt();
        while (scanner.hasNextInt()) {
            int current = scanner.nextInt();
            if (current < min) {
                min = current;
            }
        }
        System.out.println(min);
    }
}