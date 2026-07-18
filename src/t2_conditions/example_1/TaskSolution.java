package t2_conditions.example_1;

import java.util.Scanner;

public class TaskSolution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите сумму покупки");
        double price = input.nextDouble();

        if (price >= 200_000) {
            System.out.println("Вам предоставлена скидка в размере 15%: " + price * 0.85);
        } else if (price >= 100_000) {
            System.out.println("Вам предоставлена скидка в размере 10%: " + price * 0.9);
        }else if (price >= 50_000) {
            System.out.println("Вам предоставлена скидка в размере 5%: " + price * 0.95);
        } else {
            System.out.println("Скидка не доступна: " + price);
        }
    }
}
