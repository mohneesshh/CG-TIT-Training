import java.util.*;

public class QuadraticRoots {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b:");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Invalid input: a cannot be 0");
        } else {
            double D = b * b - 4 * a * c;

            if (D > 0) {
                double root1 = (-b + Math.sqrt(D)) / (2 * a);
                double root2 = (-b - Math.sqrt(D)) / (2 * a);
                System.out.println("discriminant is: " + D + " | Nature: Two Real Roots");
                System.out.println("root 1: " + root1 + " | Root 2: " + root2);
            } else if (D == 0) {
                double root = -b / (2 * a);
                System.out.println("discriminant: " + D + " | Nature: One Repeated Real Root");
                System.out.println("Root: " + root);
            } else {
                System.out.println("Discriminant: " + D + " | Nature: Complex (No Real Roots)");
            }
        }

        sc.close();
    }
}