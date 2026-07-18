package t3_loops.task_1;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Сколько $ планируете откладывать в день?");
        int amountPerDay = scanner.nextInt();

        System.out.println("Сколько дней планируете откладывать?");
        int days = scanner.nextInt();

        System.out.println("Введите цель накоплений:");
        int goal = scanner.nextInt();

        int balance = 0;

        for (int i = 1; i <= days; i++) {
            balance += amountPerDay;
            System.out.println("День " + i + ": накопили " + balance + "$");
        }

        System.out.println("За " + days + " дней накопили " + balance + "$");

        if (balance >= goal) {
            System.out.println("Цель достигнута!");
        } else {
            System.out.println("До цели осталось " + (goal - balance) + "$");
        }
    }
}