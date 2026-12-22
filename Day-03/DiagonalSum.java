
public class DiagonalSum {
    public static void main(String[] args) {

        int[][] arr = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        int n = 3;

        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < n; i++) {

            primarySum = primarySum + arr[i][i];

            secondarySum = secondarySum + arr[i][n - 1 - i];
        }

        System.out.println("Primary Diagonal : "
                + primarySum);

        System.out.println("Secondary Diagonal: "
                + secondarySum);
    }
}
