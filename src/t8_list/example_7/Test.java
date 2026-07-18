package t8_list.example_7;

import java.util.HashMap;

public class Test {
    public static void main(String[] args) {
        HashMap<String, String> countries = new HashMap<>();

        // map.put(ключ, значение); - добавление/обновление элемента
        countries.put("Казахстан", "Астана");
        countries.put("Франция", "Париж");
        countries.put("Австрия", "Вена");
        countries.put("Грузия", "Тбилиси");

        // map.remove(ключ) - удаление по ключу
        countries.remove("Грузия");

        // map.size() - размер хэш-таблицы
        System.out.println(countries.size());

        // map.get(ключ) - получение значения по ключу
        System.out.println(countries.get("Казахстан"));

        // map.keySet() - возвращает множество ключей
        System.out.println(countries.keySet());

        // map.values() - возвращает значении
        System.out.println(countries.values());

        // map.clear() - очистка хэш-таблицы
        countries.clear();


    }
}
