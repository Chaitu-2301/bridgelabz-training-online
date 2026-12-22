
public class PrimeNumbers {
    public static void main(String[] args) {

        int count = 0;

        System.out.print("Primes (10-30): [");

        for (int num = 10; num <= 30; num++) {

            boolean isPrime = true;

            for (int j = 2; j < num; j++) {

                if (num % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {

                if (count > 0) {
                    System.out.print(", ");
                }

                System.out.print(num);
                count++;
            }
        }

        System.out.println("] | Count: " + count);
    }
}
