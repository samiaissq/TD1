package EX10;

public final class MathUtil {

    // Constructeur privé pour empêcher l'instanciation
    private MathUtil() {
        // Rien ici
    }

    // Méthode clamp
    public static int clamp(int value, int min, int max) {
        if (value < min) {
            return min;
        } else if (value > max) {
            return max;
        } else {
            return value;
        }
    }
}
