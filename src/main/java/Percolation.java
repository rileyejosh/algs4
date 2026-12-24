import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {

    private final int[][] grid;
    private final WeightedQuickUnionUF wq;
    private final boolean[] siteMap;
    private final int vTopRow;
    private final int N;
    private int numOfOpenSites;
    private final int vBottomRow;
    private final static int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        if (n <= 0) throw new IllegalArgumentException("length is 0");
        this.N = n;
        numOfOpenSites = 0;
        wq = new WeightedQuickUnionUF((N * N) + 2);
        grid = new int[n][n];
        vTopRow = N * N;
        vBottomRow = N * N + 1;
        siteMap = new boolean[n * n];
        int c = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {

                grid[i][j] = c++;

            }
        }
    }

    public static void main(String[] args) {
//        Percolation p = new Percolation(2);
//
////        p.open(1, 1);
////        System.out.println(p.percolates()); // false
////
////        p.open(2, 2);
////        System.out.println(p.percolates()); // false — diagonal cells
////
////        p.open(2, 1);
////        System.out.println(p.percolates()); // true


    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        if (!inBounds(row, col, N, N)) throw new IllegalArgumentException("args outside grid range");
        if (!isOpen(row, col)) {
            return false;
        }
        return wq.find(vTopRow) == wq.find(grid[row - 1][col - 1]);

    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        if (!inBounds(row, col, N, N)) throw new IllegalArgumentException("args outside grid range");
        int c = grid[row - 1][col - 1];
        return siteMap[c];
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        if (!inBounds(row, col, N, N)) throw new IllegalArgumentException("args outside grid range");
        if (isOpen(row, col)) return;
        boolean[] visited = new boolean[N * N];

        if (!isOpen(row, col) && row == 1) {
            wq.union(vTopRow, grid[row - 1][col - 1]);
        }
        if (!isOpen(row, col) && row == N) {
            wq.union(vBottomRow, grid[row - 1][col - 1]);
        }

        int c = grid[row - 1][col - 1];
        siteMap[c] = true;
        numOfOpenSites++;

        for (int[] dir : DIRS) { // checking neighbors of (row, col)
            int newRow = (row) + dir[0];
            int newCol = (col) + dir[1];
            if (inBounds(newRow, newCol, N, N)) {

                if (isOpen(newRow, newCol) && !visited[grid[newRow - 1][newCol - 1]]) {
                    visited[grid[newRow - 1][newCol - 1]] = true;
                    wq.union(grid[row - 1][col - 1], grid[newRow - 1][newCol - 1]);

                }
            }
        }
    }

    private boolean inBounds(int r, int c, int rows, int cols) {
        return r >= 1 && r <= rows && c >= 1 && c <= cols;
    }

    private void printGrid() {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                System.out.print(grid[i][j] + "(" + siteMap[grid[i][j] - 1] + ")" + " ");
            }
            System.out.println();
        }
        System.out.println("=======");
    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        return numOfOpenSites;
    }

    // does the system percolate?
    public boolean percolates() {
        return wq.find(vTopRow) == wq.find(vBottomRow);

    }
}
