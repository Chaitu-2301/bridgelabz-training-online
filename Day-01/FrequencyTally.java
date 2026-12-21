
public class FrequencyTally {
    public static void main(String[] args) {

        int[] numbers = {3, 1, 3, 2, 1, 3, 4};

        for (int i = 0; i < numbers.length; i++) {

            boolean alreadyCounted = false;

            // Check whether the number appeared earlier
            for (int j = 0; j < i; j++) {
                if (numbers[i] == numbers[j]) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (!alreadyCounted) {

                int count = 0;

                // Count occurrences of the current number
                for (int j = 0; j < numbers.length; j++) {
                    if (numbers[i] == numbers[j]) {
                        count++;
                    }
                }

                System.out.println(numbers[i] + " -> "
                        + count + " player(s)");
            }
        }
    }
}
