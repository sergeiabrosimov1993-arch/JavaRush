import java.util.Scanner;
/*
Тепло или холодно
*/

public class Task1 {
    public static void main(String[] args) {
        String cold = "на улице холодно";
        String warm = "на улице тепло";
        //напишите тут ваш код
        Scanner scanner = new Scanner(System.in);
        int temperature = scanner.nextInt();
        System.out.println(temperature < 0 ? cold : warm);
    }
}


