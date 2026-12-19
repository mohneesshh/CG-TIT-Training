import java.util.Scanner;

public class RectangleOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // zone1
        System.out.print("bottom-left (x1 y1): ");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();

        System.out.print("top-right (x2 y2): ");
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        // zone2
        System.out.print("bottom-left (x3 y3): ");
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();

        System.out.print("top-right (x4 y4): ");
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();

        // overlap width and height
        int overlapWidth = Math.min(x2, x4) - Math.max(x1, x3);
        int overlapHeight = Math.min(y2, y4) - Math.max(y1, y3);

        // overlap check
        if (overlapWidth > 0 && overlapHeight > 0) {
            int overlapArea = overlapWidth * overlapHeight;
            System.out.println("Zones Overlap: Yes | Overlap Area: " + overlapArea + " sqm");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sqm");
        }

        sc.close();
    }
}