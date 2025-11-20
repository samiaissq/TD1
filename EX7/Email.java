package EX7;

public final class Email {

    private final String value;

    // Constructeur
    public Email(String value) {
        if (value == null || !value.contains("@")) {
            throw new IllegalArgumentException("Email invalide : doit contenir '@' et ne pas être null.");
        }
        this.value = value;
    }

    // Méthode d'accès
    public String getValue() {
        return value;
    }

    // Variante : retourner directement l'email
    @Override
    public String toString() {
        return value;
    }
}

