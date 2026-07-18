package t8_list.example_5;

import java.util.ArrayList;

public class Album {
    String name;
    int releaseYear;
    ArrayList<Song> songs;

    Album(String newName, int nReleaseYear) {
        name = newName;
        releaseYear = nReleaseYear;
        songs = new ArrayList<>();
    }

    void add(Song song) {
        songs.add(song);
    }

    void showSongs() {
        for (Song song : songs) {
            System.out.println(" - " + song.title + " ("  +song.duration+ " seconds)");
        }
    }
}
