import java.util.*;

public class MinimumNotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter amount paid: ");
        int amount = sc.nextInt();

        System.out.print("enter tkt fair: ");
        int fair = sc.nextInt();

        int owed = amount - fair;
        int[] denominations = { 500, 200, 100, 50, 20, 10, 5, 2, 1 };
        int remaining = owed;
        StringBuilder result = new StringBuilder();

        for (int note : denominations) {
            int count = remaining / note;
            if (count > 0) {
                if (result.length() > 0) {
                    result.append(" | ");
                }
                result.append(note).append("x").append(count);
                remaining %= note;
            }
        }

        System.out.println(result);
        sc.close();

    }

}
