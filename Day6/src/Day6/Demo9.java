package Day6;
public class Demo9 {

    public static void main(String[] args) {

        int[] marks = {10, 5, -3, 8, -2, 12, 4};

        int currentMarks = 0;
        int bestMarks = 0;

        for (int i = 0; i < marks.length; i++) {

            currentMarks = currentMarks + marks[i];

            if (currentMarks < 0) {
                currentMarks = 0;
            }

            if (currentMarks > bestMarks) {
                bestMarks = currentMarks;
            }
        }

        System.out.println("Best Marks = " + bestMarks);
    }
}