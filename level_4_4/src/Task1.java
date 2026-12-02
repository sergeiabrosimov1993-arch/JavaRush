/*
Показываем, что получаем
*/
import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        //напишите тут ваш код
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        String stop_name = "enough";
        while (!name.equals(stop_name)) {
            System.out.println(name);
            name = scanner.nextLine();
            if (name.equals(stop_name)) {
                break;
            }
        }
    }
}
