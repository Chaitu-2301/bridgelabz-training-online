
import java.util.Scanner;

public class BakeryBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bread loaves: ");
        int loaves = sc.nextInt();

        System.out.print("Enter number of butter buns: ");
        int buns = sc.nextInt();

        double breadCost = loaves * 40.00;
        double bunCost = buns * 15.00;
        double bagFee = 5.00;

        double total = breadCost + bunCost + bagFee;

        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n",
                loaves, breadCost);

        System.out.printf("Butter Buns (%d x Rs 15.00) : Rs %.2f%n",
                buns, bunCost);

        System.out.printf("Carry Bag Fee              : Rs %.2f%n",
                bagFee);

        System.out.printf("Total Payable               : Rs %.2f%n",
                total);

        sc.close();
    }
}
