package t8_list.task_2;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        while (true) {
            System.out.println("1. Добавить задачу");
            System.out.println("2. Распечатать все задачи");
            System.out.println("0. Завершить");
            int command = Integer.parseInt(scanner.nextLine());
            if (command == 1) {
                System.out.println("Введите задачу");
                String task = scanner.nextLine();
                if (list.contains(task)) {
                    System.out.println("Данная задача уже есть в списке");
                } else {
                    list.add(task);
                }
            } else if (command == 2) {
                for (String string : list) {
                    System.out.println(" - " + string);
                }
            } else if (command == 0) {
                break;
            }
            System.out.println();
        }
    }
}
