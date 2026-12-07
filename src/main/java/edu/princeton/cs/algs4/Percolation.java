package edu.princeton.cs.algs4;


public class Percolation {

    private final int[][] grid;
    private final WeightedQuickUnionUF wq;
    private final boolean[] siteMap;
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
        siteMap = new boolean[n * n];
        int c = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {

                grid[i][j] = c;
                if (i == 0) topRow[j] = c;
                if (i == (N - 1)) bottomRow[j] = c;
                c++;
            }
        }

    }

    public static void main(String[] args) {
//        Percolation p = new Percolation(3);
//        p.open(1, 1);
//        p.printGrid();
//        p.open(2, 1);
//        p.open(2, 2);
//        p.open(3, 2);
//
//        p.printGrid();
//        System.out.println(p.percolates());
//        System.out.println(p.numberOfOpenSites());

    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        int c = grid[row - 1][col - 1];
        if (!siteMap[c]) siteMap[c] = true;

    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        int c = grid[row - 1][col - 1];
        return siteMap[c];
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {

        if (row < 1 || row > N || col < 1 || col > N) throw new IllegalArgumentException("args outside grid range");
        if (!isOpen(row, col)) return false;


        for (int[] dir : DIRS) { // checking neighbors of (row, col)
            int newRow = (row - 1) + dir[0];
            int newCol = (col - 1) + dir[1];

            if (inBounds(newRow, newCol, N, N)) {

                if (isOpen(newRow, newCol)) wq.union(grid[row - 1][col - 1], grid[newRow - 1][newCol - 1]);
            }
        }
        for (int i = 1; i < topRow.length; i++) {
            if (isOpen(1, i) && wq.find(grid[row - 1][col - 1]) == wq.find(topRow[i - 1])) {
                return true;
            }
        }
        return false;
    }

    private boolean inBounds(int r, int c, int rows, int cols) {
        return r >= 1 && r <= rows && c >= 1 && c <= cols;
    }

    private void printGrid() {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                System.out.print(grid[i][j] + "(" + siteMap[grid[i][j]] + ")" + " ");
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
        for (boolean b : siteMap) {
            if (b) openSites++;
        }
        return openSites;
    }

    // does the system percolate?
    public boolean percolates() {

        for(int i = 0; i < )

        return false;
    }
}
