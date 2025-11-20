package EX7;

public class Main {
    public static void main(String[] args) {

        // Exemple d'email valide
        Email email1 = new Email("test@example.com");
        System.out.println("Email 1 : " + email1);

        // Exemple d'email valide
        Email email2 = new Email("contact@domain.org");
        System.out.println("Email 2 : " + email2.getValue());

        // Exemple d'email invalide → déclenche une exception
        try {
            Email invalid = new Email("invalid-email");
            System.out.println(invalid);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}

