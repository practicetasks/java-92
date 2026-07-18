package t5_methods.example_5;

public class Test {
    public static void main(String[] args) {

//        // truthy условие
//        int[] a = {1}; // true
//        if (a) {
//
//        }
//        // java
//        // php
//
//        // go
//        // python + django + fastapi
//
//        System.out.println(true + true); // 2
    }

//    public static void test() {
//
//    }

    public static int calculateDelivery(String country, String city) {
        if (country.equals("USA")) {
            if (city.equals("New York")) {
                return 0;
            } else {
                return 2;
            }
        } else if (country.equals("Germany")) {
            return 5;
        } else {
            return 7;
        }
    }
}


