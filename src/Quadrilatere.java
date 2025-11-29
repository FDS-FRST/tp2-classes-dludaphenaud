public class Quadrilatere {

    // Attributs
    private double cote1;
    private double cote2;
    private double cote3;
    private double cote4;

    // Constructeur par défaut
    public Quadrilatere() {
        this.cote1 = 2;
        this.cote2 = 3;
        this.cote3 = 2;
        this.cote4 = 3;
    }

    // Constructeur avec paramètres
    public Quadrilatere(double cote1, double cote2, double cote3, double cote4) {
        this.cote1 = cote1;
        this.cote2 = cote2;
        this.cote3 = cote3;
        this.cote4 = cote4;
    }

    // Méthode pour calculer le périmètre
    public double perimetre() {
        return cote1 + cote2 + cote3 + cote4;
    }

    // Méthode pour calculer la surface
    // ⚠️ On suppose un quadrilatère simple : rectangle (cote1 = cote3, cote2 = cote4)
    public double surface() {
        return cote1 * cote2;
    }
}

