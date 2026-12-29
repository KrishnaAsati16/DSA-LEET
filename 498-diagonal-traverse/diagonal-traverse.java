class Solution {
    private int m, n, p, q, len;
    private int[] res;
    private int[][] mat;

    public int[] findDiagonalOrder(int[][] mat) {
        this.m = mat.length; this.n = mat[0].length; this. p = m * n;
        this.res = new int[p];
        this.mat = mat;
        this.q = 0; this.len = 0;

        int sign = 1;

        for (int i = 0; i < m; i++) {
            intoRes(sign, i, 0);

            sign *= -1;
        } 

        for (int j = 1; j < n; j++) {
            intoRes(sign, m - 1, j);

            sign *= -1;
        }

        return res;
    } 

    public void intoRes(int sign, int i, int j) {
        len = Math.min(i + 1, n - j);

        int k = sign == 1 ? q : q + len - 1;

        for (int u = i, v = j; (u >= 0) && (v < n); u--, v++) {
            res[k] = mat[u][v];

            k += sign == 1 ? 1 : -1;       
        } 

        q += len;
    }
}