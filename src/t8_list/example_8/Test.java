package t8_list.example_8;

import java.util.ArrayList;
import java.util.HashMap;

public class Test {
    public static void main(String[] args) throws Exception {
        HashMap<String, ArrayList<String>> countries = new HashMap<>();

        ArrayList<String> kazakhstanCities = new ArrayList<>();
        kazakhstanCities.add("Алматы");
        kazakhstanCities.add("Астана");
        countries.put("Казахстан", kazakhstanCities);

        ArrayList<String> germanyCities = new ArrayList<>();
        germanyCities.add("Франкфурт");
        germanyCities.add("Мюнхен");
        germanyCities.add("Берлин");
        countries.put("Германия", germanyCities);

        System.out.println(countries);

    }
}
