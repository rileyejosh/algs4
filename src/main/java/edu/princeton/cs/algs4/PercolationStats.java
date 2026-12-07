package edu.princeton.cs.algs4;

public class PercolationStats {

    private final double[] results;
    private final int T;
    private final int N;

    // perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {
        if (n <= 0 || trials <= 0) throw new IllegalArgumentException();
        this.T = trials;
        this.N = n;
        results = new double[trials];

        for (int i = 0; i < trials; i++) {
            Percolation p = new Percolation(n);
            int row;
            int col;
            do {
                row = StdRandom.uniformInt(1, n + 1);
                col = StdRandom.uniformInt(1, n + 1);
                //System.out.println(row + " " + col);
                p.open(row, col);

            } while (!p.percolates());
            results[i] = (double) p.numberOfOpenSites() / (n * n);
        }

    }

    // sample mean of percolation threshold
    public double mean() {
        return StdStats.mean(results);
    }

    // sample standard deviation of percolation threshold
    public double stddev() {
        return StdStats.stddev(results);
    }

    // low endpoint of 95% confidence interval
    public double confidenceLo() {
        double margin = 1.96 * stddev() / Math.sqrt(T);
        return mean() - margin;
    }

    // high endpoint of 95% confidence interval
    public double confidenceHi() {
        double margin = 1.96 * stddev() / Math.sqrt(T);
        return mean() + margin;
    }

    public static void main(String[] args) {

        int n = StdIn.readInt();
        int T = StdIn.readInt();
        PercolationStats ps = new PercolationStats(n, T);
        System.out.println("mean = " + ps.mean());
        System.out.println("stddev = " + ps.stddev());
        System.out.println("95% confidence interval = " + "[" + ps.confidenceHi() + ", " + ps.confidenceLo() + "]");
    }
}
