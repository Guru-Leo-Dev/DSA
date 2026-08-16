package random;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class FindMissingNumberSolution {
	Object[] findNumber(int[] nums) {
		List<Integer> result = new ArrayList<>();
		List<Integer> list = new ArrayList<>();
		Arrays.sort(nums);
		int min = nums[0];
		int max = nums[nums.length - 1];
		for (int num : nums) {
			list.add(num);
		}
		for (int i = min + 1; i < max; i++) {
			if (!list.contains(i)) {
				result.add(i);
			}
			System.out.println(i);
		}
		return result.toArray();
	}
}
public class FindMissingNumber {

	public static void main(String[] args) {

//		int[] nums = { 1, 2, 4, 5 };

//		int[] nums = { 7, 8, 6, 9 };

		int[] nums = { 1, 5 };

		FindMissingNumberSolution sol = new FindMissingNumberSolution();

		Arrays.stream(sol.findNumber(nums)).forEach(System.out::println);
	}
}
