
public class MatrixRotation {
    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

       
        for (int i = 0; i < 3; i++) {
            for (int j = i; j < 3; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        for (int i = 0; i < 3; i++) {
            int left = 0;
            int right = 2;

            while (left < right) {
                int temp = arr[i][left];
                arr[i][left] = arr[i][right];
                arr[i][right] = temp;

                left++;
                right--;
            }
        }

       
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
/* 
1 2 3
4 5 6 
7 8 9

1 4 7
2 5 8
3 6 9

7 4 1
8 5 2
9 6 3

*/
