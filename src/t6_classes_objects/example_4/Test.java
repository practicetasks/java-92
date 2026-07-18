package t6_classes_objects.example_4;

public class Test {
    public static void main(String[] args) {
        // Ассоциация

        Artist artist = new Artist();
        artist.name = "Michael Jackson";
        artist.country = "US";
        artist.age = 50;

        Song song = new Song();
        song.title = "Beat it";
        song.duration = 249;
        song.performer = artist;
        song.display();

        Song song2 = new Song();
        song2.title = "Bad";
        song2.duration = 238;
        song2.performer = artist;
        song2.display();

        Song song3 = new Song();
        song3.title = "Billie Jean";
        song3.duration = 238;
        song3.display();

    }
}
