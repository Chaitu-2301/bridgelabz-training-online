import java.util.Scanner;

public class AccessRights {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        int view = 1;
        int edit = 2;
        int delete = 4;

        String viewResult;
        String editResult;
        String deleteResult;

        // Check View permission
        if ((code & view) != 0) {
            viewResult = "Yes";
        } else {
            viewResult = "No";
        }

        // Check Edit permission
        if ((code & edit) != 0) {
            editResult = "Yes";
        } else {
            editResult = "No";
        }

        // Check Delete permission
        if ((code & delete) != 0) {
            deleteResult = "Yes";
        } else {
            deleteResult = "No";
        }

        System.out.println("Code " + code
                + " -> View: " + viewResult
                + " | Edit: " + editResult
                + " | Delete: " + deleteResult);

        sc.close();
    }
}