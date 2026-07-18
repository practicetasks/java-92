package t2_conditions.example_1;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.Set;

public class Test {
    public static void main(String[] args) {
        // Условные операторы if/else if/else
        // Операторы сравнения >, <, >=, <=, !=, ==, equals
        // Арифметические операторы, +, -, /, *
        // Тип переменных: String, int, double, boolean
        // Scanner - класс для возможности ввода

        Scanner input = new Scanner(System.in);
//        String str = input.next();
//        System.out.println("Hello " + str);

        // .next() - запрос строки
        // .nextInt() - запрос целого числа
        // .nextDouble() - запрос дробного числа

//        double price = input.nextDouble();
//        int percent = 0;
//        if (price >= 200_000) {
//            percent = 15;
//        } else if (price >= 100_000) {
//            percent = 10;
//        } else if (price >= 50_000) {
//            percent = 5;
//        }
//
//        price = price - (price * percent / 100);
//        if (percent == 0) {
//            System.out.println("Скидка не доступна");
//        } else {
//            System.out.println("Сумма с " + percent + "% скидкой составляет: " + price);
//        }

        // Логические операторы: and &&, or ||, not !

//        System.out.println(true && true); // true
//        System.out.println(true && false); // false
//        System.out.println(false && true); // false
//        System.out.println(false && false); // false
//
//        System.out.println(true && true && true && true); // true
//        System.out.println(true && true && true && false); // false

//        int a = 34;
//        int b = 7;
//        int c = 28;
//        System.out.println(a >= b && c >= b);

//        String login = input.next();
//        String password = input.next();
//
//        if (login.equals("admin") && password.equals("admin1234")) {
//            System.out.println("Доступ разрешен");
//        } else {
//            System.out.println("Неверный логин или пароль");
//        }

        // Оператор OR ||
//        System.out.println(true || true); // true
//        System.out.println(true || false); // true
//        System.out.println(false || true); // true
//        System.out.println(false || false); // false

//        int hour = input.nextInt();
//        if (hour > 23 || hour < 0) {
//            System.out.println("Некорректное время");
//        } else if (hour < 6 || hour == 23) {
//            System.out.println("Доброй ночи");
//        } else if (hour < 12) {
//            System.out.println("Доброе утро");
//        } else if (hour < 18) {
//            System.out.println("Добрый день");
//        } else {
//            System.out.println("Добрый вечер");
//        }

        // если время до 6 - доброй ночи
        // если время до 12 - доброе утро
        // если время до 18 - добрый день
        // если время до 23 - добрый вечер
        // иначе - доброй ночи

        // дни месяца 31/30

//        int month = input.nextInt();
//        if (month > 12 || month < 1) {
//            System.out.println("Некорректный номер месяца");
//        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
//            System.out.println("В этом месяце 30 дней");
//        } else if (month == 2) {
//            System.out.println("В этом месяце 28 дней");
//        } else {
//            System.out.println("В этом месяце 31 день");
//        }

        // оператор or and
        // not

        // вывести сколько дней в этом месяце
        // 1,3,5,7,8,10,12 - 31 день
        // 4,6,9,11 - 30 дней
        // 2 - 28 дней
        // некорректный номер месяца


    }
}
