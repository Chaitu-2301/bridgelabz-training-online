
import java.util.Scanner;

public class HotelRoomTariff {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double baseRate = 0;

        if (room == 'S' || room == 's') {
            baseRate = 2500;
        } else if (room == 'D' || room == 'd') {
            baseRate = 4000;
        } else if (room == 'U' || room == 'u') {
            baseRate = 7000;
        } 
        else {
            System.out.println("Invalid Room Type");
            sc.close();
            return;
        }

        if (peak) {
            baseRate = baseRate + (baseRate * 25 / 100);
        }

      
        double weekendCharge = 0;
        double breakfastCharge = 0;

        if (weekend) {
            weekendCharge = 500;
        }

        if (breakfast) {
            breakfastCharge = 350;
        }

      
        double nightlyRate = baseRate + weekendCharge + breakfastCharge;
        double totalBill = nightlyRate * nights;

     
        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);

        sc.close();
    }
}
