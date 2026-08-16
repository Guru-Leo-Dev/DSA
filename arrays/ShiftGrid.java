package array;

import java.util.ArrayList;
import java.util.List;

class ShiftGridSolution {
	public List<List<Integer>> shiftGrid(int[][] grid, int k) {

		List<List<Integer>> result = new ArrayList<>();
		if (k == 0) {
			return result;
		}
		int m = grid.length;
		int n = grid[0].length;

		int[][] shifted = new int[m][n];
		int[][] tempG = grid;

		for (int a = 0; a < k; a++) {
			for (int i = 0; i < m; i++) {
				for (int j = 0; j < n; j++) {
					if (i == m - 1 && j == n - 1) {
						shifted[0][0] = tempG[i][j];
						continue;
					}
					if (j == n - 1) {
						int temp = i;
						shifted[temp + 1][0] = tempG[i][j];
						continue;
					}
					shifted[i][j + 1] = tempG[i][j];
				}
			}
			if (k > a + 1) {
				tempG = shifted;
				shifted = new int[m][n];
			}
		}
		for (int[] row : shifted) {
			List<Integer> rows = new ArrayList<>();
			for (int val : row) {
				rows.add(val);
			}
			result.add(rows);
		}
		return result;
	}
}

public class ShiftGrid {

	public static void main(String[] args) {
		ShiftGridSolution sol = new ShiftGridSolution();
//		int[][] grid = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		int[][] grid = { { 3, 8, 1, 9 }, { 19, 7, 2, 5 }, { 4, 6, 11, 10 }, { 12, 0, 21, 13 } };

		sol.shiftGrid(grid, 4);
	}
}
