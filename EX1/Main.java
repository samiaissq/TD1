package EX1;

public class Main {
    public static void main(String[] args) {

        // Création du premier rectangle
        Rectangle r1 = new Rectangle();
        r1.width = 5.0;     // initialisation de la largeur
        r1.height = 3.0;    // initialisation de la hauteur

        // Création du deuxième rectangle
        Rectangle r2 = new Rectangle();
        r2.width = 10.0;
        r2.height = 2.5;

        // Calcul des aires
        double area1 = r1.width * r1.height;
        double area2 = r2.width * r2.height;

        // Affichage
        System.out.println("Aire du rectangle 1 : " + area1);
        System.out.println("Aire du rectangle 2 : " + area2);

        /*
         BONUS :
         Si on oublie d'initialiser width ou height,
         Java leur donne automatiquement la valeur 0.0.
         Donc l'aire sera 0, sans erreur de compilation ou d’exécution.
        */
    }
}
