import java.util.*;

public class SmartThermostat {

    public static String getThermoMode(char c, int temp) {
        if (c != 'S' && c != 'W') {
            System.out.println("enter a valid season");
            return "invalid season";
        }

        String seasonName;
        String mode;

        if (c == 'S') {
            seasonName = "Summer";
            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23 && temp <= 28) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }
        } else {
            seasonName = "Winter";
            if (temp < 16) {
                mode = "High Heat";
            } else if (temp >= 16 && temp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }
        }

        return "Season: " + seasonName + " | Temp: " + temp + " C -> Mode: " + mode;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the season. (S or W): ");
        char c = Character.toUpperCase(sc.next().charAt(0));
        System.out.print("enter the temp in C: ");
        int temp = sc.nextInt();
        System.out.println(getThermoMode(c, temp));
    }
}
