/*
Минимальное из N чисел
*/

import java.util.Scanner;

public class Task2 {
    public static int[] array;

    public static void main(String[] args) throws Exception {
        //напишите тут ваш код
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        array = new int[N];
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < N; i++) {
            array[i] = scanner.nextInt();
            if (array[i] < min) {
                min = array[i];
            }
        }
        System.out.println(min);
    }
}

