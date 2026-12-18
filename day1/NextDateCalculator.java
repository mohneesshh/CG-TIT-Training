package day1;
import java.util.Scanner;

public class NextDateCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Current Date (DD-MM-YYYY): ");
        String input =sc.next();
        String[] parts = input.split("-");

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        // leap year
        boolean isLeapYear= (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        // days in the current month
        int daysInMonth;
        if (month == 2) {
            daysInMonth = isLeapYear ? 29 : 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth =30;
        } else{
            daysInMonth= 31;
        }

        // handling month and year rollover
        day++;
        if (day >daysInMonth) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }

        String nextDate = String.format("%02d-%02d-%04d", day, month, year);
        System.out.println("Next Date: " + nextDate);

        sc.close();
    }
}