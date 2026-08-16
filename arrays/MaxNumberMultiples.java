package array;

import java.util.Arrays;

class MaxNumberMultiplesSolution {
	int maxProduct(int[] nums) {
		Arrays.sort(nums);
		return (nums[nums.length - 1] - 1) * (nums[nums.length - 2] - 1);

	}
}
public class MaxNumberMultiples {
	public static void main(String[] arg) {
		MaxNumberMultiplesSolution sol = new MaxNumberMultiplesSolution();
		int[] nums = { 3, 4, 5, 2 };
		System.out.println(sol.maxProduct(nums));
	}
}
