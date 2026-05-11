import java.util.*;

public class BankersAlgorithm {
    int n, m;
    int[][] need, max, alloc;
    int[] avail;
    public BankersAlgorithm(int n, int m, int[][] max, int[][] alloc, int[] avail) {
        this.n = n;
        this.m = m;
        this.max = max;
        this.alloc = alloc;
        this.avail = avail;
        this.need = new int[n][m];
    }
    public boolean isSafe() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                need[i][j] = max[i][j] - alloc[i][j];
            }
        }
        boolean[] finish = new boolean[n];
        int[] work = Arrays.copyOf(avail, m);
        int count = 0;
        while (count < n) {
            boolean found = false;
            for (int p = 0; p < n; p++) {
                if (!finish[p]) {
                    int j;
                    for (j = 0; j < m; j++) {
                        if (need[p][j] > work[j]) break;
                    }
                    if (j == m) {
                        for (int k = 0; k < m; k++) work[k] += alloc[p][k];
                        finish[p] = true;
                        found = true;
                        count++;
                    }
                }
            }
            if (!found) return false; 
        }
        return true;
    }
}