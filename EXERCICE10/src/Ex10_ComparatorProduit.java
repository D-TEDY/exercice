import java.util.*;


class Produit {
    private final String nom;
    private final double prix;
    public Produit(String nom, double prix) { this.nom = nom; this.prix = prix; }
    public String getNom() { return nom; }
    public double getPrix() { return prix; }
    @Override public String toString() { return nom + "(" + prix + ")"; }
}


public class Ex10_ComparatorProduit {
    public static void main(String[] args) {
        List<Produit> liste = new ArrayList<>(Arrays.asList(
                new Produit("A", 10.0),
                new Produit("B", 7.5),
                new Produit("C", 12.0)
        ));
        liste.sort(Comparator.comparingDouble(Produit::getPrix).reversed()); //trie du plus cher au moins cher
        System.out.println(liste);
    }
}
