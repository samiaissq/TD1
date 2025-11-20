package EX8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Playlist {

    private String name;
    private List<String> tracks;

    // Constructeur
    public Playlist(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Le nom de la playlist ne peut pas être vide.");
        }
        this.name = name;
        this.tracks = new ArrayList<>();
    }

    // Ajouter un morceau
    public void addTrack(String track) {
        if (track == null || track.isBlank()) {
            throw new IllegalArgumentException("Le nom du morceau ne peut pas être vide.");
        }
        tracks.add(track);
    }

    // Nombre de morceaux
    public int size() {
        return tracks.size();
    }

    // Retourner une liste NON modifiable
    public List<String> getTracks() {
        return Collections.unmodifiableList(tracks);
        // OU : return List.copyOf(tracks);  (les deux options sont valides)
    }

    @Override
    public String toString() {
        return "Playlist{name='" + name + "', tracks=" + tracks + "}";
    }
}
