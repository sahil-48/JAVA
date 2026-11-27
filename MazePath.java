import java.util.*;

public class MazePath {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        mazePath();
    }

    private static boolean findMazePath(int[][] maze, int r, int c, boolean[][] seen, StringBuilder path) {
            int rows = maze.length, cols = maze[0].length;
            if (r < 0 || c < 0 || r >= rows || c >= cols || maze[r][c] != 0 || seen[r][c]) return false;
            if (r == rows - 1 && c == cols - 1) return true;
            seen[r][c] = true;
            int[] dr = {1, 0, -1, 0}, dc = {0, 1, 0, -1};
            char[] move = {'D', 'R', 'U', 'L'};
            for (int i = 0; i < 4; i++) {
                path.append(move[i]);
                if (findMazePath(maze, r + dr[i], c + dc[i], seen, path)) return true;
                path.deleteCharAt(path.length() - 1);
            }
            seen[r][c] = false;
            return false;
        }

    private static void mazePath() {
            System.out.print("Enter rows and columns, then grid values (0=open, 1=blocked): ");
            int rows = in.nextInt(), cols = in.nextInt();
            int[][] maze = new int[rows][cols];
            for (int i = 0; i < rows; i++) for (int j = 0; j < cols; j++) maze[i][j] = in.nextInt();
            boolean[][] seen = new boolean[rows][cols];
            StringBuilder path = new StringBuilder();
            if (rows > 0 && cols > 0 && findMazePath(maze, 0, 0, seen, path))
                System.out.println("Path: " + path);
            else System.out.println("No path");
        }
}

