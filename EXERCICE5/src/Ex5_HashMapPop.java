import java.util.*;


public class Ex5_HashMapPop {
    public static void main(String[] args) {
        Map<String, Integer> pop = new HashMap<>();
        pop.put("France", 67);
        pop.put("Allemagne", 83);
        pop.put("Espagne", 47);
        pop.put("Italie", 59);


        System.out.println("Population France (millions): " + pop.get("France")); //get("France") renvoie la valeur associée (ici en millions pour simplifier).
    }
}