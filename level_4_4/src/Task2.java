/*
Сумма чисел, не кратных 3
*/

public class Task2 {
    public static void main(String[] args) {
        //напишите тут ваш код
        int sum = 0;
        int i = 1;
        while (i <= 100) {
            if(i % 3 == 0){
                i++;
                continue;
            }
            sum += i;
            i++;
        }
        System.out.println(sum);
    }
}
