/*
Все любят Мамбу
*/
import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        String text = " любит меня.";
        //напишите тут ваш код
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        int a = 10;
        while (a > 0) {
            System.out.println(name + text);
            a--;
        }

    }
}


