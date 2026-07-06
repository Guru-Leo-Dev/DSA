import java.util.*;

class GridUniqPathsSoultion {

    int countPaths (int row, int col, int m, int n) {
        if(row > m || col > n) {
            return 0;
        }
        if (row == m-1 && col == n-1) {
            return 1;
        }
        return countPaths(row+1, col, m, n) + countPaths(row, col+1, m, n);
    }
    int uniquePaths(int m, int n) {
        return countPaths(0,0,m,n);

    }
}

public class GridUniqPaths {
    public static void main(String[] arg) {
        int m = 3;
        int n = 2;

        // Create Solution object
        GridUniqPathsSoultion sol = new GridUniqPathsSoultion();

        // Call the method and print result
        System.out.println("Number of ways: " + sol.uniquePaths(m, n));
    }
}
