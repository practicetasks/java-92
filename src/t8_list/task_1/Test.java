package t8_list.task_1;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        while (true) {
            System.out.print("Введите название города: ");
            String str = scanner.nextLine();
            if (str.equals("end")) {
                break;
            }
            list.add(str);
        }

        System.out.println("Добавлено элементов: " + list.size());
        System.out.println(list);
    }
}
