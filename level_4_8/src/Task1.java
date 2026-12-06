import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        int number = scanner.nextInt();

        int count = 0;
        do {
            System.out.println(text);
            count++;
        }
        while (count < number && number > 0 && number < 5);
    }
}
