package interview.prep.number;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

class DuplicateSolution {
	Set<Integer> findDuplicateV1(int[] a) {
		Set<Integer> b = new HashSet<>();
		if (a == null)
			return b;
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					b.add(a[j]);
				}
			}
		}
		return b;
	}

	Set<Integer> findDuplicate(int[] a) {
		Set<Integer> b = new LinkedHashSet<>();
		Set<Integer> c = new HashSet<>();
		if (a == null)
			return b;
		for (int i = 0; i < a.length; i++) {
			if (!c.add(a[i])) {
				b.add(a[i]);
			}
		}

		return b;
	}

}

public class Duplicate {

	public static void main(String[] args) {
		DuplicateSolution sol = new DuplicateSolution();

		System.out.println(sol.findDuplicate(new int[] { 1, 2, 3, 2, 4, 3, 5 }));
		System.out.println(sol.findDuplicate(new int[] { 1, 1, 1, 1 }));
		System.out.println(sol.findDuplicate(new int[] { 1, 2, 3 }));
		System.out.println(sol.findDuplicate(new int[] {}));

		// findDuplicates({1, 2, 3, 2, 4, 3, 5}) -> [2, 3]
		// findDuplicates({1, 1, 1, 1}) -> [1]
		// findDuplicates({1, 2, 3}) -> []
		// findDuplicates({}) -> []

	}
}
