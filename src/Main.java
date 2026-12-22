/** Demonstrates shared songs and independent playlist ordering. */
public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist dala = new Artist("Dala Echo", "indie", 2021);
        Song named = new Song("Erkebulan", aru, 185);
        Song night = new Song("Night Drive", aru, 212);
        Song paper = new Song("Paper Skies", dala, 198);
        Song city = new Song("City Lights", dala, 240);

        Artist unknownArtist = new Artist(null, " ", 1800);
        Song unknownSong = new Song(null, null, -5);
        System.out.println("Invalid artist: " + unknownArtist);
        System.out.println("Invalid song: " + unknownSong);

        Playlist morning = new Playlist("Morning", 5);
        Playlist evening = new Playlist("Evening", 4);
        morning.add(named);
        morning.add(night);
        morning.add(paper);
        evening.add(named);
        evening.add(city);

        morning.playAll();
        morning.playAll();
        morning.playAll();
        evening.playAll();
        named.like();
        named.like();
        night.like();
        city.like();

        System.out.println("\nShared song is the same object: " + (morning.get(0) == evening.get(0)));
        System.out.println("Morning plays: " + morning.get(0).getPlays()
                + ", evening plays: " + evening.get(0).getPlays());
        System.out.println("\nMorning report:");
        morning.printReport();
        System.out.println("Evening report:");
        evening.printReport();

        System.out.println("\nMove second song up: " + morning.moveUp(1));
        System.out.println("Removed: " + morning.remove(2));
        System.out.println("Most played: " + morning.mostPlayed());
        Song[] copy = morning.getSongs();
        Song originalFirst = morning.get(0);
        copy[0] = null;
        System.out.println("Changing returned array leaves playlist intact: "
                + (morning.get(0) == originalFirst));
        morning.printReport();
    }
}
