package t8_list.task_3;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        while (true) {
            System.out.println("1. Добавить задачу");
            System.out.println("2. Распечатать все задачи");
            System.out.println("3. Удалить задачу");
            System.out.println("0. Завершить");
            int command = Integer.parseInt(scanner.nextLine());
            if (command == 1) {
                System.out.println("Введите задачу");
                String task = scanner.nextLine();
                if (list.contains(task)) {
                    System.out.println("Данная задача уже есть в списке");
                } else {
                    list.add(task);
                    System.out.println("Задача успешно добавлена");
                }
            } else if (command == 2) {
                if (list.isEmpty()) {
                    System.out.println("Список пуст");
                    continue;
                }
                System.out.println("Список задач:");
                for (String string : list) {
                    System.out.println(" - " + string);
                }
            } else if (command == 3) {
                if (list.isEmpty()) {
                    System.out.println("Список пуст");
                    continue;
                }
                System.out.println();
                for (int i = 0; i < list.size(); i++) {
                    System.out.println(i + 1 + ". " + list.get(i));
                }
                System.out.println("Введите номер задачи для удаления");
                int idx = Integer.parseInt(scanner.nextLine());
                if (idx >= 1 && idx <= list.size()) {
                    String removed = list.remove(idx - 1);
                    System.out.println("Задача '" + removed + "' удалена");
                } else {
                    System.out.println("Некорректный номер задачи");
                }
            } else if (command == 0) {
                break;
            } else {
                System.out.println("Некорректная команда");
            }
            System.out.println();
        }
    }
}
