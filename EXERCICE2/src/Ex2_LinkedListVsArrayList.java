import java.util.Deque;
import java.util.LinkedList;
import java.util.ArrayList;

class Pile {
    private Deque<Integer> data = new LinkedList<>();

    // Empile un élément (ajout en tête)
    public void push(int x) {       //ajoute un element au sommet de la pile
        data.push(x);
    }

    // Dépile un élément (retrait en tête)
    public int pop() {
        return data.pop();
    }

    // Vérifie si la pile est vide
    public boolean isEmpty() {
        return data.isEmpty();
    }
}

public class Ex2_LinkedListVsArrayList {
    public static void main(String[] args) {
        // Pile LIFO avec LinkedList
        Pile p = new Pile();
        p.push(10);
        p.push(20);
        p.push(30);
        System.out.println("pop -> " + p.pop()); // doit afficher 30

        // Micro-benchmark: 1000 insertions/suppressions en tête
        final int N = 1000;
        LinkedList<Integer> ll = new LinkedList<>();
        ArrayList<Integer> al = new ArrayList<>();

        // Test LinkedList
        long t1 = System.nanoTime();
        for (int i = 0; i < N; i++) ll.addFirst(i);
        for (int i = 0; i < N; i++) ll.removeFirst();
        long linkedTime = System.nanoTime() - t1;

        // Test ArrayList
        long t2 = System.nanoTime();
        for (int i = 0; i < N; i++) al.add(0, i);   // insertion en tête
        for (int i = 0; i < N; i++) al.remove(0);   // suppression en tête
        long arrayTime = System.nanoTime() - t2;

        // Résultats
        System.out.println("LinkedList (tête) ns: " + linkedTime);
        System.out.println("ArrayList (tête) ns: " + arrayTime);
    }
}
