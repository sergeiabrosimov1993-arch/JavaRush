/*
Сломанная клавиатура
*/
import java.util.Scanner;
public class Task3 {
    public static String secret = "AmIGo";

    public static void main(String[] args) {
        //напишите тут ваш код
        Scanner scanner = new Scanner(System.in);
        String password = scanner.nextLine();
        if (secret.equalsIgnoreCase(password)) {
            System.out.println("доступ разрешен");
        } else {
            //напишите тут ваш код
            System.out.println("доступ запрещен");
        }
    }
}

