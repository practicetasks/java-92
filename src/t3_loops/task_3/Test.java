package t3_loops.task_3;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Введите пароль");
        while (true) {
            String str = input.next();
            if (str.equals("admin")) {
                break;
            }
            System.out.println("Неверный пароль, попробуйте еще раз");
        }
        System.out.println("Вход выполнен");
    }
}
