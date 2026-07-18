package t6_classes_objects.example_4;

public class Song {
    String title;
    int duration;
    Artist performer;

    void display() {
        System.out.println("Название песни: " + title);
        System.out.println("Продолжительность: " + duration);
        if (performer != null) {
            System.out.println("Исполнитель: " + performer.name);
        } else {
            System.out.println("Исполнитель: <отсутствует>");
        }
    }
}
