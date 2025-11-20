package EX4;

public class Point {

    // Attributs privés
    private int x;
    private int y;

    // Constructeur sans argument -> appelle l'autre constructeur
    public Point() {
        this(0, 0);   // chaînage de constructeurs
    }

    // Constructeur avec paramètres
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Méthode translate
    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    // Méthode d'affichage pratique
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
