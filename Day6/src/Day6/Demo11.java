package Day6;
public class Demo11 {
    public static void main(String[] args) {
        int[] marks = {80, 75, 90, 85, 70};
        int[] prefixSum = new int[marks.length];
        prefixSum[0] = marks[0];
        for (int i = 1; i < marks.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + marks[i];
        }
        int totalMarks = prefixSum[marks.length - 1];
        System.out.println("Total Marks = " + totalMarks);
    }
}