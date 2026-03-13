package com.example.gameoflife;

import java.util.Random;

/**
 * Server-side implementation of Conway's Game of Life grid and rules.
 * <p>
 * This class manages a rectangular toroidal grid (wrap-around edges) and
 * provides operations to randomize, clear, toggle cells, advance one
 * generation, and serialize the state to JSON.
 */
public class GameOfLife {
    private final int rows;
    private final int cols;
    private int[][] grid;
    private final Random rnd = new Random();

    /**
     * Create a new Game of Life instance with the given size.
     *
     * @param rows number of rows in the grid (must be &gt; 0)
     * @param cols number of columns in the grid (must be &gt; 0)
     */
    public GameOfLife(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new int[rows][cols];
        randomize();
    }

    /**
     * Randomize the grid using the default fill probability (18%).
     */
    public synchronized void randomize() {
        randomize(0.18);
    }

    /**
     * Randomize the grid with the provided probability for a cell to be alive.
     *
     * @param p probability in the range [0.0, 1.0] that a cell is alive
     */
    public synchronized void randomize(double p) {
        if (p < 0) p = 0; if (p > 1) p = 1;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = rnd.nextDouble() < p ? 1 : 0;
            }
        }
    }

    /**
     * Clear the grid (set all cells to dead).
     */
    public synchronized void clear() {
        grid = new int[rows][cols];
    }

    /**
     * Toggle the cell at the given coordinates (alive &lt;-&gt; dead).
     * Coordinates outside the grid are ignored.
     *
     * @param r row index (0-based)
     * @param c column index (0-based)
     */
    public synchronized void toggle(int r, int c) {
        if (r >= 0 && r < rows && c >= 0 && c < cols) {
            grid[r][c] = grid[r][c] == 1 ? 0 : 1;
        }
    }

    /**
     * Advance the simulation by one generation applying Conway's rules.
     */
    public synchronized void step() {
        int[][] next = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int n = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) continue;
                        int rr = (r + dr + rows) % rows;
                        int cc = (c + dc + cols) % cols;
                        n += grid[rr][cc];
                    }
                }
                next[r][c] = (grid[r][c] == 1 && (n == 2 || n == 3)) || (grid[r][c] == 0 && n == 3) ? 1 : 0;
            }
        }
        grid = next;
    }

    /**
     * Serialize the current grid state to a compact JSON object string with
     * fields `rows`, `cols`, and `grid` (2D array of 0/1 values).
     *
     * @return JSON representation of the current state
     */
    public synchronized String toJson() {
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        sb.append("\"rows\":").append(rows).append(',');
        sb.append("\"cols\":").append(cols).append(',');
        sb.append("\"grid\":[");
        for (int r = 0; r < rows; r++) {
            sb.append('[');
            for (int c = 0; c < cols; c++) {
                sb.append(grid[r][c]);
                if (c < cols - 1) sb.append(',');
            }
            sb.append(']');
            if (r < rows - 1) sb.append(',');
        }
        sb.append(']');
        sb.append('}');
        return sb.toString();
    }
}
