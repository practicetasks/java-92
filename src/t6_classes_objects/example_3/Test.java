package t6_classes_objects.example_3;

public class Test {
    public static void main(String[] args) {
//        Item firstItem = new Item();
//        firstItem.value = 50;
//
//        Item secondItem = new Item();
//        secondItem.value = firstItem.value + 1;
//
//        Item thirdItem = firstItem;
//        thirdItem.value = firstItem.value + 1;
//
//        thirdItem = firstItem;
//        secondItem = new Item();
//
//        System.out.println(firstItem.value);
//        System.out.println(secondItem.value);
//        System.out.println(thirdItem.value);


        Item firstItem = new Item();
        firstItem.value = 3;

        Item secondItem = new Item();
        secondItem.value = 3;

        System.out.println(firstItem == secondItem); // false
        System.out.println(firstItem.value == secondItem.value); // true



    }
}
