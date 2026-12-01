public class Exercice2 {
    public static void main(String[] args) {
        // Etape 1 : variables elementaires
        int entier = 32;
        double decimal = 12.75;
        String texte = "SD-RCC";
        boolean booleen = true;
        System.out.println(entier + " " + decimal + " " + texte + " " + booleen);

        // Etape 2 : typage statique (erreur de compilation si decommentee)
        // entier = "trente-deux"; // Erreur compilation : incompatible types: String cannot be converted to int

        // Etape 3 : divisions et modulo
        System.out.println("7 / 2 = " + (7 / 2));
        System.out.println("7.0 / 2 = " + (7.0 / 2));
        System.out.println("7 % 2 = " + (7 % 2));

        // Etape 4 : depassement 32 bits (int) vs 64 bits (long)
        int maxInt = 2147483647;
        System.out.println("int 2147483647 + 1 = " + (maxInt + 1));
        long maxLong = 2147483647L;
        System.out.println("long 2147483647 + 1 = " + (maxLong + 1));

        // Etape 5 : affichage des booleens
        System.out.println("Booleen : " + booleen + " | Inverse : " + (!booleen));
    }
}
