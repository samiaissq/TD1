package EX4;

public class Main {
    public static void main(String[] args) {

        // Création d'un point au départ (0,0)
        Point p = new Point();

        System.out.println("Position initiale : " + p);

        // Déplacement du point
        p.translate(5, -2);

        // Affichage des nouvelles coordonnées
        System.out.println("Après translation : " + p);
    }
}
