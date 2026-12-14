package app.backtracking;

public class Backtracking {

    private final int[][] maze;
    private final int[][] path;

    public Backtracking(int[][] maze) {
        this.maze = maze;
        this.path = new int[maze.length][maze[0].length];
    }

    //------------------------------------------------------------------------------------------------------------------

    public boolean solveMaze(int row, int col) {

        // Check boundaries
        if (row < 0 || row >= maze.length || col < 0 || col >= maze[0].length) {
            return false;
        }

        // Check if the cell is valid
        if (maze[row][col] != 1 && maze[row][col] != 3) {
            return false;
        }

        // Check if the cell is already in the current path
        if (path[row][col] == 1) {
            return false;
        }

        // Mark the current cell
        path[row][col] = 1;

        // Check if we reached the goal
        if (maze[row][col] == 3) {
            return true;
        }

        // Down
        if (solveMaze(row + 1, col)) {
            return true;
        }

        // Right
        if (solveMaze(row, col + 1)) {
            return true;
        }

        // Up
        if (solveMaze(row - 1, col)) {
            return true;
        }

        // Left
        if (solveMaze(row, col - 1)) {
            return true;
        }

        // Backtrack
        path[row][col] = 0;

        return false;
    }

    //------------------------------------------------------------------------------------------------------------------

    public void printPath() {

        for (int row = 0; row < maze.length; row++) {

            for (int col = 0; col < maze[row].length; col++) {

                if (maze[row][col] == 3) {
                    System.out.print("G ");

                } else if (path[row][col] == 1) {
                    System.out.print("* ");

                } else if (maze[row][col] == 0) {
                    System.out.print("# ");

                } else {
                    System.out.print(". ");
                }
            }

            System.out.println();
        }
    }
}