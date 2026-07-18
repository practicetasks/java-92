package t8_list.example_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Integer a = 2;
        Integer b = 3;
//        System.out.println(a.intValue() + b);


//        String[] strings = new String[5];
//        strings[0] = "Java";
//        strings[1] = "Python";
//        strings[2] = "Ruby";
//        strings[3] = "Php";
//        strings[4] = "JavaScript";
//
//        for (int i = 0; i < strings.length; i++) {
//            System.out.println(strings[i]);
//        }

//        ArrayList<String> list = new ArrayList<>();
//
//        list.add("Java");
//        list.add("Python");
//        list.add("Ruby");
//        list.add("Php");     // найден
//        list.add("JavaScript");
//
//        String elem = "C++";
//
//        if (list.contains(elem)) {
//            System.out.println("Найден");
//        } else {
//            System.out.println("Не найден");
//        }

//        // линейный поиск
//        String result = "Элемент не найден";
//        for (String str : list) {
//            if (str.equals(elem)) {
//                result = "Элемент найден";
//                break;
//            }
//        }
//        System.out.println(result);



        //   0      1      2     3      4
        // [Java, Ruby, Php, JavaScript]

//        for (int i = 0; i < list.size(); i++) {
//            System.out.println(list.get(i));
//        }

// add(elem) - добавление элемента в конец списка
// add(index, elem) - добавление элемента на позицию index
// set(index, elem) - замена элемента по index
// get(index) - получение элемента по индексу
// size() - получение количества элемента
// remove(index) - удаление элемента по индексу
// remove(elem) - удаление элемента по значению
// clear() - очищает список
// contains(elem) - проверяет, есть ли элемент в списке

        Scanner scanner = new Scanner(System.in);

        int num = Integer.parseInt(scanner.nextLine());
        String item = scanner.nextLine();

        System.out.println(num);
        System.out.println(item);



    }

//    public List<?> find(String params) {
//        return getObjects()
//                .map(x -> mapper.toDto(x));
//    }
}

// EventBus
// Наблюдатель

// producer/consumer


// Фабричный метод

// Logger log = LoggerFactory.getLogger()
// Строитель

// getName()
// name()

