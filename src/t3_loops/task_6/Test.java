package t3_loops.task_6;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int americanoCount = 0;
        int cappuccinoCount = 0;
        int latteCount = 0;

        int americanoPrice = 800;
        int cappuccinoPrice = 1000;
        int lattePrice = 1200;

        loop:
        while (true) {
            System.out.println("1. Американо — 800 тг");
            System.out.println("2. Капучино — 1000 тг");
            System.out.println("3. Латте — 1200 тг");
            System.out.println("0. Завершить");
            System.out.print("Введите номер напитка: ");

            switch (scanner.nextInt()) {
                case 1 -> {
                    System.out.println("Ваш выбор — Американо (" + americanoPrice + " тг)");
                    americanoCount++;
                }
                case 2 -> {
                    System.out.println("Ваш выбор — Капучино (" + cappuccinoPrice + " тг)");
                    cappuccinoCount++;
                }
                case 3 -> {
                    System.out.println("Ваш выбор — Латте (" + lattePrice + " тг)");
                    latteCount++;
                }
                case 0 -> {
                    System.out.println("Вы вышли из меню.");
                    break loop;
                }
                default -> System.out.println("Некорректный номер напитка, попробуйте снова.");
            }
            System.out.println();
        }

        System.out.println("\n=== Чек ===");
        int total = 0;

        if (americanoCount > 0) {
            int sum = americanoCount * americanoPrice;
            System.out.println("Американо x" + americanoCount + " = " + sum + " тг");
            total += sum;
        }
        if (cappuccinoCount > 0) {
            int sum = cappuccinoCount * cappuccinoPrice;
            System.out.println("Капучино x" + cappuccinoCount + " = " + sum + " тг");
            total += sum;
        }
        if (latteCount > 0) {
            int sum = latteCount * lattePrice;
            System.out.println("Латте x" + latteCount + " = " + sum + " тг");
            total += sum;
        }

        if (total == 0) {
            System.out.println("Вы ничего не заказали.");
        } else {
            System.out.println("Итого: " + total + " тг");
        }
    }
}