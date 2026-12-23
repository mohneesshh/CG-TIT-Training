public class PascalsTriangle {
    public static void main(String[] args) {
        int rows = 5;
        printPascalsTriangle(rows);
    }

    public static void printPascalsTriangle(int rows) {
        int[][] triangle = new int[rows][];

        for (int r = 0; r < rows; r++) {
            triangle[r] = new int[r + 1];

            // Outer edges always 1
            triangle[r][0] = 1;
            triangle[r][r] = 1;

            // Inner entries = sum of the two entries directly above
            for (int c = 1; c < r; c++) {
                triangle[r][c] = triangle[r - 1][c - 1] + triangle[r - 1][c];
            }
        }

        // print
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c <= r; c++) {
                System.out.print(triangle[r][c]);
                if (c < r) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}