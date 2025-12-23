import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

public class  scollections{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Déclare une ArrayList<Integer> notes
        ArrayList<Integer> notes = new ArrayList<>();

        // 2. Demande à l'utilisateur de saisir n notes
        System.out.print("Combien de notes voulez-vous saisir ? ");
        int n = sc.nextInt();

        // 3. Ajout des notes (chaque note doit être entre 0 et 20)
        for (int i = 0; i < n; i++) {
            int note;
            do {
                System.out.print("Saisir la note " + (i + 1) + " (0-20) : ");
                note = sc.nextInt();
            } while (note < 0 || note > 20);

            notes.add(note);
        }

        // 4. Affiche toutes les notes avec Iterator
        System.out.println("\nListe des notes :");
        Iterator<Integer> it = notes.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // 5. Affiche la note maximale et la moyenne
        int max = Collections.max(notes);
        System.out.println("\nNote maximale : " + max);

        double somme = 0;
        for (int note : notes) somme += note;
        double moyenne = somme / notes.size();
        System.out.println("Moyenne : " + moyenne);

        // 6. Suppression d’une note donnée par l'utilisateur
        System.out.print("\nEntrer une note à supprimer : ");
        int noteASupprimer = sc.nextInt();

        if (notes.contains(noteASupprimer)) {
            notes.remove((Integer) noteASupprimer);
            System.out.println("Note supprimée.");
        } else {
            System.out.println("Note non trouvée.");
        }

        // 7. Affiche la liste après suppression
        System.out.println("Liste après suppression : " + notes);

        // 8. Trier la liste
        Collections.sort(notes);
        System.out.println("Liste triée : " + notes);

        // 9. Supprimer les notes > 18 avec Iterator
        it = notes.iterator();
        while (it.hasNext()) {
            if (it.next() > 18) {
                it.remove();
            }
        }
        System.out.println("Liste après suppression des notes > 18 : " + notes);

        // 10. Chercher une note avec indexOf()
        System.out.print("\nEntrer une note à chercher : ");
        int noteRecherche = sc.nextInt();

        int index = notes.indexOf(noteRecherche);
        if (index != -1) {
            System.out.println("Note trouvée à l'index : " + index);
        } else {
            System.out.println("Note non trouvée.");
        }

        // 11. Modifier une note donnée par une autre
        System.out.print("\nEntrer la note à modifier : ");
        int ancienne = sc.nextInt();

        if (notes.contains(ancienne)) {
            System.out.print("Entrer la nouvelle note : ");
            int nouvelle = sc.nextInt();
            int idx = notes.indexOf(ancienne);
            notes.set(idx, nouvelle);
            System.out.println("Modification effectuée.");
        } else {
            System.out.println("La note n'existe pas dans la liste !");
        }

        // Affichage final
        System.out.println("\nListe finale : " + notes);

        sc.close();
    }
}