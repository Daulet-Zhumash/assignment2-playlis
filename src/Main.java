public class Main {
    public static void main(String[] args) {
        Artist radiohead = new Artist("Radiohead", "Alternative Rock", 1985);
        Artist nirvana = new Artist("Nirvana", "Grunge", 1987);

        Song creep = new Song("Creep", radiohead, 238);
        Song noSurprises = new Song("No Surprises", radiohead, 229);
        Song lithium = new Song("Lithium", nirvana, 257);
        Song personalSong = new Song("Daulet", nirvana, 180);

        Artist invalidArtist = new Artist("   ", null, 1800);
        Song invalidSong = new Song("", null, -10);
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist favorites = new Playlist("Favorites", 5);
        Playlist rockMix = new Playlist("Rock Mix", 5);
        favorites.add(creep);
        favorites.add(noSurprises);
        favorites.add(lithium);
        favorites.add(personalSong);
        rockMix.add(lithium); // The same Song object is shared by both playlists.
        rockMix.add(creep);

        favorites.playAll();
        favorites.playAll();
        rockMix.playAll();
        creep.like();
        creep.like();
        lithium.like();

        System.out.println("\n--- Favorites report ---");
        favorites.printReport();
        System.out.println("\n--- Rock Mix report ---");
        rockMix.printReport();

        System.out.println("\nShared song plays in Favorites: " + favorites.get(2).getPlays());
        System.out.println("Shared song plays in Rock Mix: " + rockMix.get(0).getPlays());

        favorites.moveUp(2);
        System.out.println("\nAfter moveUp(2): " + favorites);
        System.out.println("Most played: " + favorites.mostPlayed());
        System.out.println("Removed: " + favorites.remove(3));

        Song[] copy = favorites.getSongs();
        if (copy.length > 0) copy[0] = null;
        System.out.println("Original first song after changing copy: " + favorites.get(0));
        System.out.println("Radiohead active in 2026: " + radiohead.isActiveIn(2026));
    }
}
