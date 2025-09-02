
import java.util.*;

public class Ex9_BinarySearch {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(Arrays.asList(1, 2, 5, 5, 6, 9));
        int i1 = Collections.binarySearch(nums, 5); // trouvé
        int i2 = Collections.binarySearch(nums, 7); // absent
        System.out.println("Index de 5: " + i1);
        if (i2 < 0) {
            int insertionPoint = -i2 - 1;
            System.out.println("7 absent, point d'insertion: " + insertionPoint);
        }
    }
}
