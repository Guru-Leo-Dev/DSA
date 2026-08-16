package array;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class maxProductSolution {
	int maxProduct(int n) {
		List<Integer> nums = new ArrayList<>();
		int temp = n;
		while (temp >= 10) {
			nums.add(temp % 10);
			temp = temp / 10;
		}
		nums.add(temp);
		nums = nums.stream().sorted(Comparator.reverseOrder()).toList();
		return nums.get(0) * nums.get(1);
	}

	int maxProductv2(int n) {
		List<Integer> nums = new ArrayList<>();
		int temp = n;
		while (temp >= 10) {
			nums.add(temp % 10);
			temp = temp / 10;
		}
		nums.add(temp);
		nums = nums.stream().sorted(Comparator.reverseOrder()).toList();
		return nums.get(0) * nums.get(1);
	}
}
public class maxProduct {

	public static void main(String[] arg) {
		maxProductSolution sol = new maxProductSolution();
//		System.out.println(sol.maxProduct(13));
//		System.out.println("--------------------------");
//		System.out.println(sol.maxProduct(22));
//		System.out.println("--------------------------");
//		System.out.println(sol.maxProduct(124));
//		System.out.println("--------------------------");
		System.out.println(sol.maxProduct(1030));
	}
}
