package EX2;

public class Rectangle {

    // Attributs privés
    private double width;
    private double height;

    // Constructeur
    public Rectangle(double width, double height) {
        setWidth(width);   // on utilise les setters pour vérifier les valeurs
        setHeight(height);
    }

    // Getter pour width
    public double getWidth() {
        return width;
    }

    // Setter pour width (refuse les valeurs négatives)
    public void setWidth(double w) {
        if (w < 0) {
            throw new IllegalArgumentException("La largeur ne peut pas être négative !");
        }
        this.width = w;
    }

    // Getter pour height
    public double getHeight() {
        return height;
    }

    // Setter pour height (refuse les valeurs négatives)
    public void setHeight(double h) {
        if (h < 0) {
            throw new IllegalArgumentException("La hauteur ne peut pas être négative !");
        }
        this.height = h;
    }

    // Méthode area()
    public double area() {
        return width * height;
    }
}

