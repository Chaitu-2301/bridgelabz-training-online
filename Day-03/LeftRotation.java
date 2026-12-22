
import java.util.Arrays;

public class LeftRotation {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60};

        int k = 2;
        int n = arr.length;

        k = k % n;

        int[] temp = new int[n];

        // Copy elements after k to the beginning
        for (int i = 0; i < n - k; i++) {

            temp[i] = arr[i + k];
        }

        // Copy first k elements to the end
        for (int i = 0; i < k; i++) {

            temp[n - k + i] = arr[i];
        }

        System.out.println("Updated Shelf: "
                + Arrays.toString(temp));
    }
}
