import java.util.*;

public class NQueens {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        nQueens();
    }

    private static boolean placeQueen(int row, int n, int[] columns) {
            if (row == n) return true;
            for (int c = 0; c < n; c++) {
                boolean safe = true;
                for (int r = 0; r < row; r++) {
                    if (columns[r] == c || Math.abs(columns[r] - c) == row - r) { safe = false; break; }
                }
                if (safe) {
                    columns[row] = c;
                    if (placeQueen(row + 1, n, columns)) return true;
                }
            }
            return false;
        }

    private static void nQueens() {
            System.out.print("Enter n (1 to 14): ");
            int n = in.nextInt();
            if (n < 1 || n > 14) { System.out.println("n must be between 1 and 14."); return; }
            int[] columns = new int[n];
            if (!placeQueen(0, n, columns)) { System.out.println("No solution"); return; }
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) System.out.print(columns[r] == c ? "Q " : ". ");
                System.out.println();
            }
        }
}

