import java.util.List;
import java.util.ArrayList;

public class ArrayListBase {
    public static void main(String[] args) {
        List<String> noms = new ArrayList<>();   //creation de la liste
        noms.add("Alice");
        noms.add("Bob");
        noms.add("Charlie");
        noms.add("Diana");
        noms.add("Ethan");

        System.out.println("Liste initiale: " + noms);

        noms.remove(2); // supprime "Charlie"

        System.out.println("Après suppression index 2: " + noms);
    }
}


