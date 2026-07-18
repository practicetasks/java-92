import java.util.Scanner;

public class Task {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Введите первое число");
        int a = input.nextInt();

        System.out.println("Выберите операцию (+, -, /, *)");
        String operation = input.next();

        System.out.println("Введите второе число");
        int b = input.nextInt();

        if (operation.equals("+")) {
            System.out.println("Результат: " + (a + b));
        } else if (operation.equals("-")) {
            System.out.println("Результат: " + (a - b));
        } else if (operation.equals("/")) {
            if (b == 0) {
                System.out.println("На ноль делить нельзя");
            }else {

                System.out.println("Результат: " + (a / b));
            }
    } else if (operation.equals("*")) {
        System.out.println("Результат: " + (a * b));
    }
    }
}
