package EX2;

public class Main {
    public static void main(String[] args) {

        // Création de deux rectangles avec le constructeur
        Rectangle r1 = new Rectangle(5, 3);
        Rectangle r2 = new Rectangle(2, 10);

        // Modification via setters
        r1.setWidth(8);
        r1.setHeight(4);

        // Affichage avec getters + area()
        System.out.println("Rectangle 1 : largeur = " + r1.getWidth()
                           + ", hauteur = " + r1.getHeight()
                           + ", aire = " + r1.area());

        System.out.println("Rectangle 2 : largeur = " + r2.getWidth()
                           + ", hauteur = " + r2.getHeight()
                           + ", aire = " + r2.area());

        // Exemple : setter avec valeur négative => exception
        // r1.setWidth(-5);  // ceci va déclencher IllegalArgumentException
    }
}

