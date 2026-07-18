package t3_loops.task_4;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] drinks = {"Американо", "Капучино", "Латте", "Флэт-Уайт"};
        while (true) {
            System.out.println("1. Американо");
            System.out.println("2. Капучино");
            System.out.println("3. Латте");
            System.out.println("0. Завершить");

            int drink = input.nextInt();
            if (drink == 1) {
                System.out.println("Американо готовится, ожидайте...");
            } else if (drink == 2) {
                System.out.println("Капучино готовится, ожидайте...");
            } else if (drink == 3) {
                System.out.println("Латте готовится, ожидайте...");
            } else if (drink == 0) {
                System.out.println("Вы вышли из меню напитков");
                break;
            } else {
                System.out.println("Неверный номер напитка");
            }
        }
    }
}
