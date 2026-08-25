package Day6;
import java.util.HashSet;
public class Demo16{
    public static void main(String[] args) {
        Integer[] array1 = {10, 20, 30, 40};
        Integer[] array2 = {30, 40, 50, 60};
        HashSet<Integer> union = new HashSet<>();
        for (int i = 0; i < array1.length; i++) {
            union.add(array1[i]);
        }
        for (int i = 0; i < array2.length; i++) {
            union.add(array2[i]);
        }

        System.out.println("Union of arrays:");

        for (Integer number : union) {
            System.out.println(number);
        }
    }
}