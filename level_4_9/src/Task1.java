
import java.util.Scanner;

/*
Площадь круга
*/

public class Task1 {
    public static void main(String[] args) {
        //напишите тут ваш код
        Scanner in = new Scanner(System.in);
        int radius = in.nextInt();
        double pi = 3.14;
        double s = pi * radius * radius;
        int result = (int) s;
        System.out.println(result);

    }
}
