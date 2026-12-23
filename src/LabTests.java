public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Radiohead", "Rock", 1985);
        check("normal artist name", artist.getName().equals("Radiohead"));
        check("normal artist active year", artist.isActiveIn(2020));
        check("boundary debut year 1900 is accepted", new Artist("A", "B", 1900).getDebutYear() == 1900);
        check("boundary debut year 2026 is accepted", new Artist("A", "B", 2026).getDebutYear() == 2026);
        check("invalid artist name becomes unknown", new Artist(" ", "Rock", 2000).getName().equals("Unknown artist"));
        check("invalid artist year becomes zero", new Artist("A", "B", 1899).getDebutYear() == 0);

        Song song = new Song("Creep", artist, 185);
        check("normal duration formatting", song.duration().equals("3:05"));
        check("like is rejected before play", !song.like());
        song.play();
        check("like accepted after play", song.like());
        check("like rate is 1.0", song.likeRate() == 1.0);
        check("invalid song title becomes Untitled", new Song(null, artist, 100).getTitle().equals("Untitled"));
        check("invalid song duration becomes unknown", new Song("X", artist, 0).duration().equals("-:--"));

        Playlist playlist = new Playlist("Test", 2);
        Song second = new Song("Second", artist, 60);
        check("add normal song", playlist.add(song));
        check("reject duplicate same object", !playlist.add(song));
        check("add second song", playlist.add(second));
        check("reject add when full", !playlist.add(new Song("Third", artist, 90)));
        check("invalid get returns null", playlist.get(-1) == null);
        check("moveUp first index rejected", !playlist.moveUp(0));
        check("moveUp swaps songs", playlist.moveUp(1) && playlist.get(0) == second);
        check("remove returns removed song", playlist.remove(0) == second);
        check("remove closes gap", playlist.get(0) == song && playlist.getCount() == 1);
        Song[] copy = playlist.getSongs();
        copy[0] = null;
        check("getSongs returns independent array", playlist.get(0) == song);
        check("empty playlist mostPlayed is null", new Playlist("Empty", 1).mostPlayed() == null);

        System.out.println("\nPassed: " + passed + " | Failed: " + failed);
    }
}
