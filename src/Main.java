public class Main {
    public static void main(String[] args) {

        // Quadrilatère avec le constructeur par défaut
        Quadrilatere q1 = new Quadrilatere();

        // Quadrilatère avec valeurs personnalisées
        Quadrilatere q2 = new Quadrilatere(4, 6, 4, 6);

        // Affichage des résultats
        System.out.println("Quadrilatère 1");
        System.out.println("Le Périmètre du quadrilatere 1 est : " + q1.perimetre());
        System.out.println("La Surface du quadrilatere 1 est : " + q1.surface());

        System.out.println("\nQuadrilatère 2");
        System.out.println("Le Périmètre du quadrilatere 2 est : " + q2.perimetre());
        System.out.println("La Surface du quadrilatere 2 est : " + q2.surface());
    }
}
