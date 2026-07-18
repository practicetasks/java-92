package t6_classes_objects.arr.example_1;

public class Test {
    public static void main(String[] args) {
        User[] users = new User[5];

        User bob = new User();
        bob.email = "bob@mail.com";
        bob.login = "bob22";
        bob.country = "UK";
        users[0] = bob;

        users[1] = new User();
        users[1].login = "jack";
        users[1].email = "jack@mail.com";
        users[1].country = "Ireland";

        users[2] = new User();
        users[2].login = "sam";
        users[2].email = "sam@mail.com";
        users[2].country = "Finland";

        for (int i = 0; i < 5; i++) {
            if (users[i] != null) {
                System.out.println(users[i].login);
            }
        }
    }
}
