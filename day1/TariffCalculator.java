package day1;
import java.util.Scanner;

public class TariffCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Zone: ");
        char zone=sc.next().charAt(0);
        System.out.print("Weight: ");
        double weight =sc.nextDouble();

        System.out.print("Hazardous?: ");
        boolean isHazardous = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Priority: ");
        boolean isPriority = sc.next().equalsIgnoreCase("Yes");

        double ratePerKg = 0.0;
        switch (zone) {
            case 'N' : ratePerKg =  12.0; break;
            case 'S' :ratePerKg = 15.0;break;
            case 'E' : ratePerKg =18.0; break;
            case 'W' : ratePerKg =14.0;break;
            default : {
                System.out.println("Invalid zone entered.");
                break;
            }
        };

        if (ratePerKg == 0.0) {
            sc.close();
            return;
        }

        double zoneBaseCharge = weight * ratePerKg;
        double heavyFee = (weight > 50) ? zoneBaseCharge * 0.10 : 0.0;
        double hazardFee = isHazardous ? 500.0 : 0.0;

        double combinedTotal = zoneBaseCharge + heavyFee + hazardFee;

        double finalTotal = isPriority ? combinedTotal * 1.25 : combinedTotal;

        System.out.println("Zone base charge:" + String.format("%.2f", zoneBaseCharge));
        System.out.println("Heavy Fee (10%) :" + String.format("%.2f", heavyFee));
        System.out.println("Hazard Escort Fee:" + String.format("%.2f", hazardFee));
        System.out.println("Priority Total  :" + String.format("%.2f", finalTotal));

        sc.close();
    }
}