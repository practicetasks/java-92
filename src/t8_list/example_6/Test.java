package t8_list.example_6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Vienna");
        cities.add("Astana");
        cities.add("Tokyo");
        cities.add("Toronto");


        for (int i = 0; i < cities.size(); i++) {
            if (cities.get(i).equals("Toronto")) {
                cities.set(i, "Ottawa");
                break;
            }
        } // n операций

//        System.out.println(cities);


        Scanner scanner = new Scanner(System.in);

        HashMap<String, String> countries = new HashMap<>();
        countries.put("Austria", "Vienna");
        countries.put("Kazakhstan", "Astana");
        countries.put("Japan", "Tokyo");
        countries.put("Canada", "Toronto");

        for (String key : countries.keySet()) {
            System.out.println(key + " " + countries.get(key));
        }


        // Бананы=1290
        // Яблоко=1090
        // Апельсины=1790
        // Ананасы=null

        // Вывести название и стоимость всех товаров прибавляя к стоимости 15%:
        // название=Бананы, стоимость=1290
        // название=Яблоко, стоимость=1090
        // название=Апельсины, стоимость=2190



//        for (String value : countries.values()) {
//            System.out.println(value);
//        }



//        System.out.println("Введите страну");
//        String str = scanner.nextLine();
//
//        if (countries.containsKey(str)) {
//            System.out.println("Столица: " + countries.get(str));
//        } else {
//            System.out.println("Страна не найдена");
//        }



//        System.out.println(countries);
//
//        countries.put("Canada", "Ottawa"); // 1 операция
//        System.out.println(countries);

        // Создать хэш-таблицу товары (HashMap<String, Integer>)
        // Бананы=1290
        // Яблоко=1090
        // Апельсины=1790

        // Обновить значение Апельсина на 2190.
        // Прибавить 20% на Бананы

//        System.out.println(countries.keySet());
//        countries.values();

    }
}
