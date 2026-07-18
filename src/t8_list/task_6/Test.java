package t8_list.task_6;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Введите имя студента (exit для завершения): ");
            String name = scanner.next();
            if (name.equals("exit")) {
                break;
            }

            System.out.print("Введите оценку: ");
            int score = scanner.nextInt();
            students.put(name, score);
        }

        System.out.println("\nСтуденты:");
        students.forEach((name, score) -> System.out.println(" - " + name + ": " + score));
        double avg = students.values().stream().mapToDouble(Double::valueOf).average().orElse(0);
        System.out.println("Средняя оценка: " + avg);

        Map.Entry<String, Integer> entry = students.entrySet().stream()
                .reduce((curEntry, acc) -> curEntry.getValue() > acc.getValue() ? curEntry : acc)
                .orElseThrow();
        System.out.println("Студент с самой наивысшей оценкой: " + entry.getKey() + " (" + entry.getValue() + ")");
    }
}
