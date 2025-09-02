import java.util.*;


public class Ex11_PriorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(); // est un min-heap par défaut → renvoie le plus petit d’abord
        pq.add(5); pq.add(1); pq.add(3);
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}