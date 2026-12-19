import java.util.*;

public class HotelCharges {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter roomType: ");
        char roomType = sc.next().toUpperCase().charAt(0);

        System.out.print("enter no of nights: ");
        int nights = sc.nextInt();

        System.out.print("is peak (y/n): ");
        boolean isPeak = sc.next().equalsIgnoreCase("y");

        System.out.print("is weekend (y/n): ");
        boolean isWeekend = sc.next().equalsIgnoreCase("y");

        System.out.print("include breakfast (y/n): ");
        boolean hasBreakfast = sc.next().equalsIgnoreCase("y");

        double baseRate = 0;

        if (roomType == 'S') {
            baseRate = 2500;
        } else if (roomType == 'D') {
            baseRate = 4000;
        } else if (roomType == 'U') {
            baseRate = 7000;
        } else {
            System.out.println("Invalid room type.");
            sc.close();
            return;
        }

        double nightlyRate = baseRate;

        if (isPeak) {
            nightlyRate = nightlyRate + (baseRate * 0.25);
        }
        if (isWeekend) {
            nightlyRate = nightlyRate + 500;
        }
        if (hasBreakfast) {
            nightlyRate = nightlyRate + 350;
        }

        double totalBill = nightlyRate * nights;

        System.out.println("Nightly Rate : Rs " + nightlyRate);
        System.out.println(nights + "-Night Total: Rs " + totalBill);

        sc.close();
    }
}