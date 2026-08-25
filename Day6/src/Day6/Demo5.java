package Day6;
public class Demo5 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java class");
        sb.append(" Programming language");
        System.out.println(sb);
        sb.insert(11, "is a");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
    }
}