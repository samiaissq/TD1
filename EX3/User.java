package EX3;

public class User {

    // Attributs privés
    private String username;
    private String email;

    // Constructeur
    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    // Méthode toString()
    @Override
    public String toString() {
        return "User{username='" + username + "', email='" + email + "'}";
    }
}

