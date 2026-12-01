/*
Работать или не работать: вот в чем вопрос
*/

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        //напишите тут ваш код
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        if(number <= 20 || number >= 60) {
            System.out.println("можно не работать");
        }
    }
}
