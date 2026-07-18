package t6_classes_objects.example_5;

import java.util.Scanner;

public class User {
    String name;
    String role;
    String lastname;
    int age;

    User(String newName, String newLastname, int newAge) {
        name = newName;
        lastname = newLastname;
        age = newAge;
        role = "USER";
    }

    User() {

    }
}
