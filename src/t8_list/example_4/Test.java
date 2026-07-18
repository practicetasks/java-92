package t8_list.example_4;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        ArrayList<Song> list = new ArrayList<>();
        list.add(new Song("Billie Jean", "Pop", 214));
        list.add(new Song("Ауырмайды журек", "Тойские песни", 214));

        for (Song song : list) {
            System.out.println(song.title + " " + song.genre + " – " + song.duration);
        }

    // Product{String name, double price, String category}
    // - создать ArrayList<Product>
    // - заполнить несколькими объектами
    // - распечатать все товары
    // - распечатать сумму всех товаров

    }
}
