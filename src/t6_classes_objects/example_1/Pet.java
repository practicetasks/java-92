package t6_classes_objects.example_1;

// Заготовка для создания объекта
public class Pet {
    String name;
    String color;
    int age;
    int weight;

    void printInfo() {
        System.out.println("Имя: " + name);
        System.out.println("Цвет: " + color);
        System.out.println("Возраст: " + age);
        System.out.println("Вес: " + weight);
    }

    void eat() {
        System.out.println("Питомец " + name + " кушает....");
        weight += 5;
    }

    void jump() {
        System.out.println("Питомец " + name + " прыгает....");
        weight -= 1;
    }
}
