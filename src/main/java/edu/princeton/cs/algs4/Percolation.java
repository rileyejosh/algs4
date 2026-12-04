package edu.princeton.cs.algs4;

import java.util.HashMap;

public class Percolation {

    private int[][] grid;
    private WeightedQuickUnionUF wq;
    private HashMap<Integer, Boolean> siteMap;
    private int[] topRow;
    private int[] bottomRow;
    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        wq = new WeightedQuickUnionUF(n*n);
        grid = new int[n][n];
        siteMap = new HashMap<>();
        int c = 1;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid.length; j++) {
                grid[i][j] = c++;
                siteMap.put(grid[i][j], false);
                //DEBUG: System.out.println(i + " " + j  + " " + grid[i][j]);
            }
        }
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        if(!siteMap.get(grid[row-1][col-1])) siteMap.put(grid[row][col], true);
    }


    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {

        return siteMap.get(grid[row-1][col-1]);
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        return false;
    }

    // returns the number of open sites
    public int numberOfOpenSites() {

        return 0;
    }

    // does the system percolate?
    public boolean percolates() {
        return false;
    }

    public static void main(String[] args) {
        Percolation p = new Percolation(3);


    }
}
