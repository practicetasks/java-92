package t5_methods.example_4;

public class Test {
    public static void main(String[] args) {
        int resultAdd = add(5, 6);
        System.out.println("Результат: " + resultAdd);

        String capital = getCapital("France");
        System.out.println(capital);
    }

    public static String getCapital(String country) {
        if (country.equals("Kazakhstan")) {
            return "Astana";
        } else if (country.equals("France")) {
            return "Paris";
        } else if (country.equals("Japan")) {
            return "Tokyo";
        } else {
            return "Country not found";
        }
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
