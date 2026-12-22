import java.util.*;

public class ParcelDelivery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("is frigile? (true/false)");
        boolean Fragile = sc.nextBoolean();
        System.out.println("is isperishable? ");
        boolean Perishable = sc.nextBoolean();
        System.out.println("is express? ");
        boolean Express = sc.nextBoolean();
        System.out.println("enter distance: ");
        int distance = sc.nextInt();

        if (Fragile)
            score += 40;
        if (Perishable)
            score += 50;
        if (Express)
            score += 30;
        if (distance > 200)
            score += 20;

        String tier = "";
        if (score >= 80) {
            tier = "Urgent";
        } else if (score >= 40) {
            tier = "Fast";
        } else {
            tier = "Standard";
        }

        System.out.println("score: " + score);
        System.out.println("tier: " + tier);

    }
}
