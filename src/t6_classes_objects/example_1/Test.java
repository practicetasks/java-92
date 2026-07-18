package t6_classes_objects.example_1;

public class Test {
    public static void main(String[] args) {
        Pet bobik = new Pet();
        bobik.name = "Бобик";
        bobik.color = "Серый";
        bobik.age = 2;
        bobik.weight = 500;
        bobik.printInfo();

        bobik.eat();

        bobik.printInfo();

        bobik.jump();
        bobik.printInfo();

//        Pet muhtar = new Pet();
//        muhtar.name = "Мухтар";
//        muhtar.color = "Коричневый";
//        muhtar.age = 5;
//        muhtar.weight = 2000;
//        muhtar.printInfo();


//        String ownerName = "Влад";
//        int ownerAge = 23;

    }
}
