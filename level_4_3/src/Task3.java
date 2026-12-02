/*
Суммирование
*/
import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        //напишите тут ваш код
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        while (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            sum += number;
        }
        System.out.println(sum);

    }
}



