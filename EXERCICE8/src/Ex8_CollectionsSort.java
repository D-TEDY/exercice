import java.util.*;


public class Ex8_CollectionsSort {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(Arrays.asList(5, 2, 9, 1, 5, 6));
        Collections.sort(nums);   //Collections.sort applique l’ordre naturel croissant pour les Integer
        System.out.println(nums);
    }
}