package edu.princeton.cs.algs4;

import java.util.HashMap;
import java.util.Map;

public class Percolation {

    private final int[][] grid;
    private final WeightedQuickUnionUF wq;
    private final Map<Integer, Boolean> siteMap;
    private final int[] topRow;
    private final int N;
    private final int[] bottomRow;
    private final static int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        if (n <= 0) throw new IllegalArgumentException("length is 0");
        this.N = n;
        wq = new WeightedQuickUnionUF(n * n);
        grid = new int[n][n];
        topRow = new int[n];
        bottomRow = new int[n];
        siteMap = new HashMap<>();
        int c = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {

                grid[i][j] = c;
                if (i == 0) topRow[j] = c;
                if (i == n - 1) bottomRow[j] = c;
                siteMap.put(grid[i][j], false);
                c++;
            }
        }
        //System.out.println("BOTTOM ARRAY: " + Arrays.toString(bottomRow));
        printGrid();
    }

    public static void main(String[] args) {
        Percolation p = new Percolation(2);
        p.open(0, 0);
        p.open(0, 1);
        p.open(1, 0);
        //System.out.println("IS FULL: " + p.isFull(1, 0));
        System.out.println("PERCOLATES: " + p.percolates());

    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {

        if (!siteMap.get(grid[row][col])) siteMap.put(grid[row][col], true);

    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        printGrid();
        return siteMap.get(grid[row][col]);
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {

        if (row < 0 || col > N) throw new IllegalArgumentException("args outside grid range");
        if (!isOpen(row, col)) return false;

        int openTopSite = -1;

        for (int[] dir : DIRS) {// Example: Checking neighbors of (row, col)
            int newRow = (row) + dir[0];
            int newCol = (col) + dir[1];

            if (inBounds(newRow, newCol, N, N)) {

                int nSite = grid[newRow][newCol];
                if (isOpen(newRow, newCol)) wq.union(grid[row][col], grid[newRow][newCol]);
            }
        }
        for (int i = 0; i < topRow.length; i++) {
            if (isOpen(0, i) && wq.find(grid[row][col]) == wq.find(topRow[i])) {
                return true;
            }
        }
        printGrid();

        return false;
    }

    private boolean inBounds(int r, int c, int rows, int cols) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    private void printGrid() {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                System.out.print(grid[i][j] + "(" + siteMap.get(grid[i][j]) + ")" + " ");
            }
            System.out.println();
        }
        System.out.println("=======");
    }

    private void printTopRow() {
        for (int i : topRow)
            System.out.print(i + " ");
        System.out.println("=======");
    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        int openSites = 0;
        for (Map.Entry<Integer, Boolean> entry : siteMap.entrySet()) {
            if (entry.getValue()) openSites++;
        }
        return openSites;
    }

    // does the system percolate?
    public boolean percolates() {

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                if (isOpen(i, j)) {
                    if (isFull(i, j)) {
                        for (int[] dir : DIRS) {// Example: Checking neighbors of (row, col)
                            int newRow = i + dir[0];
                            int newCol = j + dir[1];

                            if (inBounds(newRow, newCol, N, N)) {

                                int nSite = grid[newRow][newCol];
                                if (isOpen(newRow, newCol)) wq.union(grid[i][j], grid[newRow][newCol]);
                            }
                        }
                        for (int k = 0; k < bottomRow.length; k++) {
                            if (isOpen(grid.length - 1, k) && wq.find(grid[i][j]) == wq.find(bottomRow[k])) {
                                return true;
                            }
                        }
                    }
                }

            }
        }


        return false;
    }
}
