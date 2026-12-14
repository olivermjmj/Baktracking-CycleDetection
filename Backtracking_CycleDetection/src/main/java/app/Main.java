package app;

import app.backtracking.Backtracking;
import app.floyd.FloydDemo;

public class Main {

    public static void main(String[] args) {

        //Backtracking
        int[][] maze = {
                {1, 0, 1, 1, 1, 0},
                {1, 1, 1, 0, 1, 0},
                {0, 0, 1, 0, 1, 1},
                {0, 1, 1, 1, 0, 1},
                {0, 1, 0, 0, 0, 1},
                {0, 1, 1, 1, 1, 3}
        };

        Backtracking backtracking = new Backtracking(maze);

        if (backtracking.solveMaze(0, 0)) {

            System.out.println("Solution found!");
            backtracking.printPath();

        } else {

            System.out.println("No solution found.");
        }

        //Floyd
        System.out.println("\nFloyd's Cycle Detection");

        FloydDemo.run();
    }
}