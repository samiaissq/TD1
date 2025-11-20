package EX5;

public class Temperature {
    private double value;
    private static final double ABSOLUTE_ZERO = -273.15;

    // Constructeur avec validation
    public Temperature(double value) {
        if (value < ABSOLUTE_ZERO) {
            throw new IllegalArgumentException(
                "Erreur : La température ne peut pas être inférieure au zéro absolu (-273.15°C). " +
                "Valeur reçue : " + value + "°C"
            );
        }
        this.value = value;
    }

    // Getter
    public double getValue() {
        return value;
    }

    // Setter avec validation
    public void setValue(double value) {
        if (value < ABSOLUTE_ZERO) {
            throw new IllegalArgumentException(
                "Erreur : La température ne peut pas être inférieure au zéro absolu (-273.15°C). " +
                "Valeur reçue : " + value + "°C"
            );
        }
        this.value = value;
    }
}