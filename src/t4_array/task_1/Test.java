package t4_array.task_1;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] drinks = {"Американо", "Капучино", "Латте", "Флэт-Уайт", "Эспрессо"};
        while (true) {
            for (int i = 0; i < drinks.length; i++) {
                System.out.println(i + 1 + ". " + drinks[i]);
            }
            System.out.println("0. Завершить");
            System.out.println("Выберите напиток: ");

            int idx = input.nextInt();
            if (idx == 0) {
                break;
            }

            if (idx >= 1 && idx <= drinks.length) {
                System.out.println(drinks[idx - 1] + " готовится, ожидайте...");
            } else {
                System.out.println("Неверный номер напитка");
            }
        }
    }
}
