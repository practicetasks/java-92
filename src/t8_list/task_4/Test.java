package t8_list.task_4;

import java.util.HashMap;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        HashMap<String, Double> currencyRates = new HashMap<>();
        currencyRates.put("USD", 487.46);
        currencyRates.put("EUR", 559.08);
        currencyRates.put("RUB", 6.67);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите сумму в KZT");
        int tenge = scanner.nextInt();

        currencyRates.keySet().forEach(x -> System.out.println("- " + x));

        System.out.println("\nВведите валюту");
        String key = scanner.next();

        if (currencyRates.containsKey(key)) {
            System.out.println(tenge + " тг в " + key + " составляет: " + (tenge / currencyRates.get(key)));
        } else {
            System.out.println("Валюта не найдена");
        }
    }
}
