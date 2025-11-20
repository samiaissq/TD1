package EX8;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Création d'une playlist
        Playlist myPlaylist = new Playlist("Mes chansons préférées");

        // Ajout de morceaux
        myPlaylist.addTrack("Bohemian Rhapsody");
        myPlaylist.addTrack("Imagine");
        myPlaylist.addTrack("Stairway to Heaven");

        // Affichage du nombre de morceaux
        System.out.println("Nombre de morceaux : " + myPlaylist.size());

        // Récupération et affichage de la liste des morceaux
        List<String> tracks = myPlaylist.getTracks();
        System.out.println("Morceaux : " + tracks);

        // Test : tentative de modification de la liste retournée
        try {
            tracks.add("Nouvelle chanson"); // Va lancer une exception
        } catch (UnsupportedOperationException e) {
            System.out.println("Impossible de modifier la liste externe !");
        }
    }
}
