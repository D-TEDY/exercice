import java.util.*;


public class Ex4_TreeSetTrie {
    public static void main(String[] args) {
        Set<String> mots = new TreeSet<>();// TreeSet maintient les éléments triés selon l’ordre naturel (Comparable) ou un Comparator fourni.
        mots.add("Brad");
        mots.add("Tedy");
        mots.add("Cyril");
        System.out.println(mots); // ordre naturel (alphabétique)
    }
}