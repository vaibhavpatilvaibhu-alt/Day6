package Day6;
import java.util.HashSet;
public class Demo15 {
    public static void main(String[] args) {
        String[] names1 = {"Vaibhav", "Rahul", "Amit"};
        String[] names2 = {"Rahul", "Rohan", "Amit"};
        HashSet<String> union = new HashSet<>();
        for (int i = 0; i < names1.length; i++) {
            union.add(names1[i]);
        }
        for (int i = 0; i < names2.length; i++) {
            union.add(names2[i]);
        }
        System.out.println("Union of Names:");
        for (String name : union) {
            System.out.println(name);
        }
    }
}