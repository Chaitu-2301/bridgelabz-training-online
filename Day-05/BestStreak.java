
public class BestStreak {
    public static void main(String[] args) {

        int[] profit = {-2, 1, -3, 4, -1, 2, 1, -5};

        int currentSum = profit[0];
        int maxSum = profit[0];

        for (int i = 1; i < profit.length; i++) {

          
            if (currentSum + profit[i] > profit[i]) {
                currentSum = currentSum + profit[i];
            } else {
                currentSum = profit[i];
            }

           
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }

        System.out.println("Best Unbroken Streak Total: " + maxSum);
    }
}
