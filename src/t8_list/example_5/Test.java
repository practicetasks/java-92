package t8_list.example_5;

public class Test {
    public static void main(String[] args) {
        Album album = new Album("Abbey Road", 1969);

        album.add(new Song("Come together", 167));
        album.add(new Song("Something", 178));
        album.add(new Song("Octopus's garden", 200));

        album.showSongs();

    }
}
