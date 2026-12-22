/** Checks normal, boundary, and invalid cases without a test library. */
public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        artistChecks();
        songChecks();
        playlistChecks();
        System.out.println("\npassed: " + passed + " | failed: " + failed);
    }

    private static void artistChecks() {
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        check("artist stores name and genre", artist.getName().equals("Aru Nova")
                && artist.getGenre().equals("pop"));
        check("artist stores debut year", artist.getDebutYear() == 2018);
        check("artist active after debut", artist.isActiveIn(2020));
        check("artist inactive before debut", !artist.isActiveIn(2017));
        check("debut year is inclusive", artist.isActiveIn(2018));
        check("first valid year accepted", new Artist("A", "g", 1900).getDebutYear() == 1900);
        check("last valid year accepted", new Artist("A", "g", 2026).getDebutYear() == 2026);
        Artist unknown = new Artist(null, "  ", 1899);
        check("invalid artist uses defaults", unknown.getName().equals("Unknown artist")
                && unknown.getGenre().equals("other") && unknown.getDebutYear() == 0);
        check("unknown debut is never active", !unknown.isActiveIn(2026));
        check("future debut rejected", new Artist("A", "g", 2027).getDebutYear() == 0);
        check("artist formats unknown year", unknown.toString().equals("Unknown artist (other)"));
    }

    private static void songChecks() {
        Artist artist = new Artist("A", "g", 2000);
        Song song = new Song("Track", artist, 185);
        check("song retains artist reference", song.getArtist() == artist);
        check("song stores title and seconds", song.getTitle().equals("Track") && song.getSeconds() == 185);
        check("duration pads seconds", song.duration().equals("3:05"));
        check("new song has no plays or likes", song.getPlays() == 0 && song.getLikes() == 0);
        check("like rate is zero without plays", song.likeRate() == 0.0);
        check("cannot like before a play", !song.like());
        song.play();
        check("play increments count", song.getPlays() == 1);
        check("one like after a play", song.like() && song.getLikes() == 1);
        check("extra like rejected", !song.like() && song.getLikes() == 1);
        song.play();
        check("like rate is a double", song.likeRate() == 0.5);
        check("second play permits another like", song.like() && song.getLikes() == 2);
        check("minimum duration accepted", new Song("A", artist, 1).duration().equals("0:01"));
        check("maximum duration accepted", new Song("A", artist, 3600).duration().equals("60:00"));
        Song invalid = new Song(" ", null, 3601);
        check("invalid song uses defaults", invalid.getTitle().equals("Untitled")
                && invalid.getArtist().getName().equals("Unknown artist")
                && invalid.getSeconds() == 0 && invalid.duration().equals("-:--"));
        check("negative duration rejected", new Song("A", artist, -1).getSeconds() == 0);
    }

    private static void playlistChecks() {
        Artist artist = new Artist("A", "g", 2000);
        Song first = new Song("First", artist, 60);
        Song second = new Song("Second", artist, 90);
        Song sameTitle = new Song("First", artist, 30);
        Playlist list = new Playlist("Mix", 3);
        check("playlist stores name and capacity", list.getName().equals("Mix") && list.getCapacity() == 3);
        check("empty playlist has no most played", list.getCount() == 0 && list.mostPlayed() == null);
        check("add first song", list.add(first) && list.get(0) == first);
        check("same object rejected", !list.add(first) && list.getCount() == 1);
        check("distinct song with same title accepted", list.add(sameTitle));
        check("add second song", list.add(second) && list.getCount() == 3);
        check("full playlist rejects add", !list.add(new Song("Extra", artist, 5)));
        check("total seconds sums songs", list.totalSeconds() == 180);
        check("most played uses first on tie", list.mostPlayed() == first);
        second.play();
        check("most played finds highest", list.mostPlayed() == second);
        check("move up swaps neighbors", list.moveUp(2) && list.get(1) == second
                && list.get(2) == sameTitle);
        check("remove shifts remaining songs", list.remove(1) == second && list.getCount() == 2
                && list.get(1) == sameTitle);
        list.playAll();
        check("playAll plays each remaining song", first.getPlays() == 1 && sameTitle.getPlays() == 1);

        Playlist shared = new Playlist("Other", 2);
        shared.add(first);
        shared.playAll();
        check("shared song has shared play count", list.get(0).getPlays() == 2
                && shared.get(0).getPlays() == 2);
        check("minimum capacity is one", new Playlist("A", 0).getCapacity() == 1);
        check("maximum capacity is one hundred", new Playlist("A", 101).getCapacity() == 100);
        Playlist invalid = new Playlist(null, -4);
        check("invalid name defaults", invalid.getName().equals("New playlist"));
        check("null song rejected", !invalid.add(null));
        check("invalid indexes rejected", list.get(-1) == null && list.get(2) == null
                && list.remove(9) == null && !list.moveUp(0) && !list.moveUp(2));

        Song[] copy = list.getSongs();
        check("returned array has count length", copy.length == list.getCount());
        copy[0] = null;
        check("changing returned array leaves playlist intact", list.get(0) == first);
    }
}
