package random;

import java.util.ArrayList;
import java.util.List;

class SmallestMissingNumberSolution {
	int findTheNumber(int[] nums) {
		if (nums.length == 1) {
			return nums[0] + 1;
		}
		List<Integer> lst = new ArrayList<>();
		for (int num : nums) {
			lst.add(num);
		}
		int sum = 0;
		int current = 0;
		int next = 0;
		for (int i = 0; i < lst.size() - 1; i++) {
			current = nums[i];
			next = nums[i + 1];
			if (sum == 0)
			sum += current;
			if (current + 1 == next) {
				sum += next;
			} else {
				break;
			}
		}
		if (lst.contains(sum)) {
			while (lst.contains(++sum)) {

			}
		}
		return sum;
	}
}

public class SmallestMissingNumber {

	public static void main(String[] arg) {
//		int[] nums = { 1, 2, 3, 2, 5 };
//		int[] nums = { 3, 4, 5, 1, 12, 14, 13 };
//		int[] nums = { 29, 30, 31, 32, 33, 34, 35, 36, 37 };
		int[] nums = { 38 };
		SmallestMissingNumberSolution sol = new SmallestMissingNumberSolution();
		System.out.println(sol.findTheNumber(nums));
	}
}
