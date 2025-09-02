import java.util.*;


public class Ex3_HashSetDoublons {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>(Arrays.asList(10, 20, 30, 20, 40)); //Hashet elimine les doublons
        System.out.println(set);
    }
}