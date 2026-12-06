/*
Удаляем одинаковые строки
*/

import java.util.Scanner;

public class Task1 {
    public static String[] strings;

    public static void main(String[] args) {
        //напишите тут ваш код
        Scanner scanner = new Scanner(System.in);
        strings = new String[6];
        for (int i = 0; i < strings.length; i++) {
            strings[i] = scanner.nextLine();
        }
        for (int i = 0; i < strings.length; i++) {
            if (strings[i] == null) {
                continue;
            }
            boolean isDuplicate = false;

            for (int j = i + 1; j < strings.length; j++) {
                if (strings[i].equals(strings[j])) {
                    strings[j] = null;
                    isDuplicate = true;
                }
            }
            if (isDuplicate) {
                strings[i] = null;
            }
        }

        for (int i = 0; i < strings.length; i++) {
            System.out.print(strings[i] + ", ");
        }
    }
}
