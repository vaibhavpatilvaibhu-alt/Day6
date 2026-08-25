package Day6;
public class Demo12 {
    public static void main(String[] args) {
        int[] marks = {80, 75, 90, 85, 70};
        int[] prefixSum = new int[marks.length];
        prefixSum[0] = marks[0];
        for (int i = 1; i < marks.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + marks[i];
        }
        int studentMarks1 = prefixSum[2];
        int studentMarks2 = prefixSum[3] - prefixSum[0];
        int studentMarks3 = prefixSum[4] - prefixSum[1];
        System.out.println("Student Marks 1 = " + studentMarks1);
        System.out.println("Student Marks 2 = " + studentMarks2);
        System.out.println("Student Marks 3 = " + studentMarks3);
    }
}