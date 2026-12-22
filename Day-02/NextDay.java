import java.util.Scanner;

public class NextDay {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

    
        boolean leap = false;

        if (year % 400 == 0 ||
           (year % 4 == 0 && year % 100 != 0)) {
            leap = true;
        }

        if (leap) {
            daysInMonth[1] = 29;
        }


        if (month < 1 || month > 12 ||
            day < 1 || day > daysInMonth[month - 1]) {

            System.out.println("Invalid date");

        } else {

    
            if (day < daysInMonth[month - 1]) {
                day++;
            } else {
                day = 1;

                if (month < 12) {
                    month++;
                } else {
                    month = 1;
                    year++;
                }
            }

            System.out.println("Next date: "
                + day + "-" + month + "-" + year);
        }

        sc.close();
    }
}