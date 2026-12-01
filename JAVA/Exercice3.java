import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

public class Exercice3 {
    public static double moyenne(ArrayList<Double> notes) {
        double somme = 0.0;
        for (double n : notes) {
            somme += n;
        }
        return somme / notes.size();
    }

    public static String mention(double m) {
        if (m >= 16) return "Tres bien";
        if (m >= 14) return "Bien";
        if (m >= 12) return "Assez bien";
        if (m >= 10) return "Passable";
        return "Ajourne";
    }

    public static void main(String[] args) {
        ArrayList<Double> notes = new ArrayList<>(Arrays.asList(12.5, 9.0, 14.0, 16.5));
        for (int i = 0; i < notes.size(); i++) {
            System.out.println("Note " + (i + 1) + " : " + notes.get(i));
        }

        double m = moyenne(notes);
        System.out.printf(Locale.US, "Moyenne : %.2f (%s)%n", m, mention(m));

        notes.add(11.0);
        System.out.printf(Locale.US, "%d notes, moyenne : %.2f%n", notes.size(), moyenne(notes));

        try {
            System.out.println(notes.get(10));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}

