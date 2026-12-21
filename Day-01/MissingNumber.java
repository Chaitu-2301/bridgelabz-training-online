
public class MissingNumber {
    public static void main(String[] args) {

        int[] numbers = {1, 2, 4, 5, 6};

        int n = numbers.length + 1;

        // Calculate expected sum
        int expectedSum = n * (n + 1) / 2;

        // Calculate actual sum
        int actualSum = 0;

        for (int i = 0; i < numbers.length; i++) {
            actualSum += numbers[i];
        }

        // Find missing number
        int missingNumber = expectedSum - actualSum;

        System.out.println("Missing Seal Number: "
                + missingNumber);
    }
}
