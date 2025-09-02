import java.util.*;


public class Ex7_LinkedHashMapCarnet {
    public static void main(String[] args) {
        Map<String, String> carnet = new LinkedHashMap<>(); //LinkedHashMap parcourt les éléments dans l’ordre d’insertion.
        carnet.put("Alice", "alice@mail.com");
        carnet.put("Bob", "bob@mail.com");
        carnet.put("Charlie", "charlie@mail.com");


        System.out.println("Ordre d'insertion conservé:");
        for (Map.Entry<String, String> e : carnet.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}