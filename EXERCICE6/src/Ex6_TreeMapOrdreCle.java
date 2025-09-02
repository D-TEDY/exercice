import java.util.*;


public class Ex6_TreeMapOrdreCle {
    public static void main(String[] args) {
        Map<String, Double> produits = new TreeMap<>(); //TreeMap trie par les clés (ordre naturel des String);
        produits.put("Banane", 1.2);
        produits.put("Ananas", 2.5);
        produits.put("Cerise", 3.0);


// Itération triée par clé
        for (Map.Entry<String, Double> e : produits.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}