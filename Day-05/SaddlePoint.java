
public class SaddlePoint {
    public static void main(String[] args) {

        int[][] arr = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        for (int i = 0; i < 3; i++) {

            int min = arr[i][0];
            int col = 0;

            
            for (int j = 0; j < 3; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }

           
            boolean flag = true;

            for (int k = 0; k < 3; k++) {
                if (arr[k][col] > min) {
                    flag = false;
                    break;
                }
            }

           
            if (flag) {
                System.out.println("Saddle Point: " + min);
                System.out.println("Row: " + (i + 1) + ", Col: " + (col + 1));
            }
        }
    }
}

/*
 {3, 7, 8},
 {9, 11, 13},
 {15, 16, 17}

 
       min from row  max from col 
row 1      3            no          no saddle
row 2      9            no          no saddle
row 3      15           yes         saddle point

*/