package interview.prep.number;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class TwoSumSolution {
	List<Integer> twoSum(int[] a, int b) {

		List<Integer> c = new ArrayList<>();

		if (a == null) {
			return c;
		}
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (Integer.compare(Math.addExact(a[i], a[j]), b) == 0) {
					c.add(i);
					c.add(j);
					return c;
				}
			}
		}

		return c;
	}

	static int[] twoSumV2(int[] nums, int target) {
		if (nums == null)
			return new int[] {};

		Map<Integer, Integer> seen = new HashMap<>(); // value -> index
		for (int i = 0; i < nums.length; i++) {
			int need = target - nums[i];
			if (seen.containsKey(need)) {
				return new int[] { seen.get(need), i };
			}
			seen.put(nums[i], i);
		}
		return new int[] {};
	}
}

public class TwoSum {

	public static void main(String[] args) {
		TwoSumSolution sol = new TwoSumSolution();
		System.out.println(sol.twoSum(new int[] { 2, 7, 11, 15 }, 9));
		System.out.println(sol.twoSum(new int[] { 3, 2, 4 }, 6));
		System.out.println(sol.twoSum(new int[] { 3, 3 }, 6));

//		twoSum({2, 7, 11, 15}, 9)   ->  [0, 1]      (2 + 7 = 9)
//		twoSum({3, 2, 4}, 6)        ->  [1, 2]      (2 + 4 = 6, not 3 + 3 using index 0 twice)
//		twoSum({3, 3}, 6)           ->  [0, 1]
	}
}
