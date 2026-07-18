package t4_array.example_1;

import java.util.Scanner;

public class Task {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] drinks = {"Американо", "Капучино", "Латте", "Эспрессо", "Флейт-Уайт"};
        int[] drinksPrice = {800, 1000, 1200, 1400, 1600, 1800};
        int[] countDrinks = new int[drinksPrice.length];
        int sum = 0;

        while (true) {
            for (int i = 0; i < drinks.length; i++) {
                System.out.println(i + 1 + ". " + drinks[i]);
            }
            System.out.print("Введите номер напитка: ");
            int index = input.nextInt();
            if (index == 0) {
                System.out.println("Вы вышли из меню напитков.");
                break;
            } else if (index > drinks.length || index < 0) {
                System.out.println("Неверный номер напитка");
            } else {
                System.out.println(drinks[index - 1] + " готовится, ожидайте...");
                countDrinks[index - 1] += 1;
            }
        }

        System.out.println("=== Чек ===");
        for (int i = 0; i < countDrinks.length; i++) {
            if (countDrinks[i] != 0) {
                System.out.println(i + 1 + ". " + drinks[i] + " x" + countDrinks[i] + " = " + (countDrinks[i] * drinksPrice[i]));
                sum += countDrinks[i] * drinksPrice[i];
            }
        }
        System.out.println("Итого: " + sum);
    }
}
