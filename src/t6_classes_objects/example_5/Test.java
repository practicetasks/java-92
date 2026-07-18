package t6_classes_objects.example_5;

public class Test {
    public static void main(String[] args) {
//        User user = new User();
//        user.name = "bob";
//        user.age = 28;

        User user = new User("bob", "marley", 28);

        System.out.println(user.name);
        System.out.println(user.lastname);
        System.out.println(user.age);
        System.out.println(user.role);

        User user1 = new User("bob", "marley", 28);
        user1.role = "ADMIN";
        System.out.println(user1.role);

        User user2 = new User();
        user2.name = "Jack";




    }
}
