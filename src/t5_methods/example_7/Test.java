package t5_methods.example_7;

public class Test {
    public static void main(String[] args) {
//        processOrder("Наушники", 259_990, "Kazakhstan", "Astana");

//        char symbol = 'A';
//        System.out.println((char) (symbol + 3));

        // ascii - 127
        // unicode -

        // ё

        // 1040 - 1071
        // 1072 - 1103

        // 65 - 90
        int a = 'Z';
        System.out.println(a);

        // [а-яё]


    }

    // void - метод ничего не возвращает
    // все кроме void - метод, что-то возвращает

    public static void processOrder(String category, double price, String country, String city) {
        double priceWithDiscount = calculateDiscount(category, price);
        double delivery = calculateDelivery(country, city) * 470;

        double total = priceWithDiscount + delivery;

        System.out.println("Изначальная сумма: " + price);
        System.out.println("Сумма со скидкой: " + priceWithDiscount);
        System.out.println("Доставка: " + delivery);
        System.out.println("Итоговая сумма: " + total);
        System.out.println();
    }

    public static double calculateDelivery(String country, String city) {
        if (country.equals("USA")) {
            if (city.equals("Los Angeles")) {
                return 0;
            } else {
                return 5;
            }
        } else if (country.equals("Germany")) {
            if (city.equals("Berlin")) {
                return 12;
            } else {
                return 15;
            }
        } else if (country.equals("Kazakhstan")) {
            return 17;
        } else {
            return 20;
        }
    }

    public static double calculateDiscount(String category, double price) {
        if (category.equals("Ноутбуки")) {
            return price * 0.9;
        } else if (category.equals("Смартфоны")) {
            return price * 0.85;
        } else if (category.equals("Наушники")) {
            return price * 0.9;
        } else {
            return price;
        }
    }
}
