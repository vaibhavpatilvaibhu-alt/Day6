package Day6;

import java.util.HashSet;
public class Demo18 {
    public static void main(String[] args) {
        String[] array1 = {"vvp", "vkk", "vsc"};
        String[] array2 = {"vvp", "apple", "ban"};
        HashSet<String> set1 = new HashSet<>();
        for (int i = 0; i < array1.length; i++) {
            set1.add(array1[i]);
        }
        System.out.println("Intersection of arrays:");
        for (int i = 0; i < array2.length; i++) {
            if (set1.contains(array2[i])) {
                System.out.println(array2[i]);
            }
        }
    }
}