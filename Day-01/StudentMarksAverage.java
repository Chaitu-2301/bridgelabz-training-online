
public class StudentMarksAverage {
    public static void main(String[] args) {

        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        // Calculate student averages (row-wise)
        for (int i = 0; i < marks.length; i++) {

            int sum = 0;

            for (int j = 0; j < marks[i].length; j++) {
                sum += marks[i][j];
            }

            double average = (double) sum / marks[i].length;

            System.out.printf("Student %d Avg: %.2f%n",
                    i + 1, average);
        }

        // Calculate subject averages (column-wise)
        for (int j = 0; j < marks[0].length; j++) {

            int sum = 0;

            for (int i = 0; i < marks.length; i++) {
                sum += marks[i][j];
            }

            double average = (double) sum / marks.length;

            System.out.printf("Subject %d Avg: %.2f%n",
                    j + 1, average);
        }
    }
}
