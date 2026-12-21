import java.util.Scanner;

public class AccessRightsChecker {

    public static String checkPermissions(int code) {
        final int VIEW = 1;
        final int EDIT = 2;
        final int DELETE = 4;

        String canView = (code & VIEW) != 0 ? "Yes" : "No";
        String canEdit = (code & EDIT) != 0 ? "Yes" : "No";
        String canDelete = (code & DELETE) != 0 ? "Yes" : "No";

        return "Code " + code + " -> View: " + canView
                + " | Edit: " + canEdit
                + " | Delete: " + canDelete;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int permissionCode = sc.nextInt();
        System.out.println(checkPermissions(permissionCode));
        sc.close();
    }
}