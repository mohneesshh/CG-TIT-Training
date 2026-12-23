public class SaddlePointSpotter {
    public static void main(String[] args) {
        int[][] grid = {
                { 3, 7, 8 },
                { 9, 11, 13 },
                { 15, 16, 17 }
        };

        saddlePoint(grid);
    }

    public static void saddlePoint(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean found = false;

        for (int i = 0; i < rows; i++) {
            // minimum value in row i and its col idx
            int rowMin = grid[i][0];
            int colIdx = 0;
            for (int j = 1; j < cols; j++) { // ith row mw traverse
                if (grid[i][j] < rowMin) {
                    rowMin = grid[i][j];
                    colIdx = j;
                }
            }

            // if rowMin is the max in its column
            boolean isColMax = true;
            for (int k = 0; k < rows; k++) { // rowmin ke col me travrese
                if (grid[k][colIdx] > rowMin) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.println("Saddle Point: " + rowMin + " at (Row " + (i + 1) + ", Col " + (colIdx + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point found.");
        }
    }
}