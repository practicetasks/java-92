package t3_loops.task_5;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int total = 0;

        while (true) {
            System.out.println("1. Американо — 800 тг");
            System.out.println("2. Капучино — 1000 тг");
            System.out.println("3. Латте — 1200 тг");
            System.out.println("0. Завершить");
            System.out.print("Введите номер напитка: ");

            switch (scanner.nextInt()) {
                case 1 -> {
                    System.out.println("Ваш выбор — Американо (800 тг)");
                    total += 800;
                }
                case 2 -> {
                    System.out.println("Ваш выбор — Капучино (1000 тг)");
                    total += 1000;
                }
                case 3 -> {
                    System.out.println("Ваш выбор — Латте (1200 тг)");
                    total += 1200;
                }
                case 0 -> {
                    System.out.println("Вы вышли из меню.");
                    System.out.println("Итоговая сумма заказа: " + total + " тг");
                    return;
                }
                default -> System.out.println("Некорректный номер напитка, попробуйте снова.");
            }
            System.out.println();
        }
    }
}
