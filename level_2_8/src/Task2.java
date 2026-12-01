import java.util.Scanner;

/*
Считывание чисел
*/

public class Task2 {

    public static void main(String[] args) {
        //напишите тут ваш код
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        int d = (a + b + c) / 3;
        System.out.println(d);

    }
}