import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        double glass = 0.5;
        Scanner scanner = new Scanner(System.in);
        boolean name = scanner.nextBoolean();
        if (name) {
            int a = (int) Math.ceil(glass);
            System.out.println(a);
        } else {
            int b = (int) Math.floor(glass);
            System.out.println(b);
        }
    }
}
