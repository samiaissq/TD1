package EX3;

public class Main {
    public static void main(String[] args) {

        // Création de deux utilisateurs distincts
        User u1 = new User("bob", "bob@example.com");
        User u2 = new User("alice", "alice@example.com");

        // Affichage avec toString()
        System.out.println(u1);
        System.out.println(u2);

        // Références
        u2 = u1;  // u2 pointe maintenant vers le même objet que u1

        // Test de comparaison des références
        System.out.println(u1 == u2);
    }
}
