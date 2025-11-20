package EX9;

public class IdGenerator {

    private static long next = 1;

    // Variante thread-safe : ajouter synchronized si besoin
    public static synchronized long nextId() {
        long current = next;
        next++;
        return current;
    }
}

