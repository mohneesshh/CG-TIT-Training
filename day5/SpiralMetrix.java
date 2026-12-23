import java.util.*;

public class SpiralMetrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

        int top = 0, left = 0, right = arr.length - 1, bottom = arr[0].length - 1;
        while (top <= bottom && left <= right) {

            for (int i = left; i <= right; i++) {
                System.out.print(arr[top][i]);
            }
            for (int j = top + 1; j <= bottom; j++) {
                System.out.print(arr[j][right]);
            }

            for (int i = right - 1; i >= left; i--) {
                if (top == bottom)
                    break;
                System.out.print(arr[bottom][i]);
            }
            for (int j = bottom - 1; j >= top + 1; j--) {
                if (left == right)
                    break;
                System.out.print(arr[j][left]);
            }
            left++;
            top++;
            right--;
            bottom--;
        }
        System.out.println();
        sc.close();

    }
}