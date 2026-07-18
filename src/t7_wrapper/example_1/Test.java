package t7_wrapper.example_1;

import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.HashMap;

public class Test {
    public static void main(String[] args) {
        // Приведения

        // Примитивные типы
        // byte 1 байт от -128 до 127
        // short 2 байт от -65тыс до 65тыс
        // int 4 байта -2млрд до +2млрд
        // long 8 байтов 9223372036854775807

//        byte a = 23;
//        int b = a; // автоматическое приведение
////        System.out.println(b);
//
//        int c = 5000;
//        byte d = (byte) c; // явное приведение
//        System.out.println(d);

//        double a = 23.9;
//        int b = (int) a;
//
//        System.out.println(b);
//
//        int c = 23;
//        double d = c; //

        // float 4 байта
        // double 8 байтов

        // char
        // boolean - 1 бит

//        char symbol = 'A';
//        System.out.println(symbol);
//
//        String str = "Hello";
//        System.out.println(str.charAt(0));
//
//        char[] chars = {'H', 'e', 'l', 'l', 'o'};
//        System.out.println(chars[0]);


        // Классы обертки

        // byte, short, int, long
        // float, double
        // char
        // boolean


//        int b = 0;
//        Integer a = null;

        // - null
        // - методы
        // - Коллекций

//        int a = Integer.max(5, 6);
//        System.out.println(a);

        String str = "34.1";
        double x = Double.parseDouble(str);
        System.out.println(x > 20);

        // int -> Integer -> целое число
        // byte - Byte
        // short - Short
        // int - Integer
        // long - Long
        // float - Float
        // double - Double
        // char - Character
        // boolean - Boolean


        int a = max("34.1", "99.9");
        System.out.println(a);

    }

    public static int max(String a, String b) {
        int num1 = (int) Double.parseDouble(a);
        int num2 = (int) Double.parseDouble(b);
        if(num1 > num2) {
            return num1;
        }
        return num2;

//        return Integer.max(
//                (int) Double.parseDouble(a),
//                (int) Double.parseDouble(b)
//        );
    }
}
