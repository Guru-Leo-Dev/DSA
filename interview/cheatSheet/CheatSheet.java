package interview.cheatSheet;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 25 most-asked HackerRank / interview coding problems (Cognizant-style).
 * Compile: javac Solutions25.java Run: java Solutions25
 */
public class CheatSheet {

	// 1. Reverse a String
	static String reverseString(String s) {
		return new StringBuilder(s).reverse().toString();
	}

	// 2. Palindrome check
	static boolean isPalindrome(String s) {
		int i = 0, j = s.length() - 1;
		while (i < j)
			if (s.charAt(i++) != s.charAt(j--))
				return false;
		return true;
	}

	// 3. Anagram check
	static boolean isAnagram(String a, String b) {
		if (a.length() != b.length())
			return false;
		char[] x = a.toCharArray(), y = b.toCharArray();
		Arrays.sort(x);
		Arrays.sort(y);
		return Arrays.equals(x, y);
	}

	// 4. Factorial (long overflows after 20!)
	static long factorial(int n) {
		long r = 1;
		for (int i = 2; i <= n; i++)
			r *= i;
		return r;
	}

	// 5. Prime check
	static boolean isPrime(int n) {
		if (n < 2)
			return false;
		for (int i = 2; (long) i * i <= n; i++)
			if (n % i == 0)
				return false;
		return true;
	}

	// 6. Fibonacci series (first n terms)
	static List<Long> fibonacci(int n) {
		List<Long> out = new ArrayList<>();
		long a = 0, b = 1;
		for (int i = 0; i < n; i++) {
			out.add(a);
			long t = a + b;
			a = b;
			b = t;
		}
		return out;
	}

	// 7. Missing number 1..N (array has N-1 numbers)
	static int missingNumber(int[] a, int n) {
		return n * (n + 1) / 2 - Arrays.stream(a).sum();
	}

	// 8. Min and max
	static int[] minMax(int[] a) {
		int min = a[0], max = a[0];
		for (int x : a) {
			min = Math.min(min, x);
			max = Math.max(max, x);
		}
		return new int[] { min, max };
	}

	// 9. Remove duplicates, preserving order
	static int[] removeDuplicates(int[] a) {
		Set<Integer> set = new LinkedHashSet<>();
		for (int x : a)
			set.add(x);
		return set.stream().mapToInt(Integer::intValue).toArray();
	}

	// 10. Frequency of each element
	static Map<Integer, Integer> frequency(int[] a) {
		Map<Integer, Integer> f = new LinkedHashMap<>();
		for (int x : a)
			f.merge(x, 1, Integer::sum);
		return f;
	}

	// 11. Two Sum (indices)
	static int[] twoSum(int[] a, int target) {
		Map<Integer, Integer> seen = new HashMap<>();
		for (int i = 0; i < a.length; i++) {
			Integer j = seen.get(target - a[i]);
			if (j != null)
				return new int[] { j, i };
			seen.put(a[i], i);
		}
		return new int[] { -1, -1 };
	}

	// 12. Second largest distinct element (returns Integer.MIN_VALUE if none)
	static int secondLargest(int[] a) {
		int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
		for (int x : a) {
			if (x > first) {
				second = first;
				first = x;
			} else if (x > second && x != first)
				second = x;
		}
		return second;
	}

	// 13. Maximum subarray sum (Kadane)
	static int maxSubArray(int[] a) {
		int cur = a[0], best = a[0];
		for (int i = 1; i < a.length; i++) {
			cur = Math.max(a[i], cur + a[i]);
			best = Math.max(best, cur);
		}
		return best;
	}

	// 14. First repeating character (returns '\0' if none)
	static char firstRepeating(String s) {
		Set<Character> seen = new HashSet<>();
		for (char c : s.toCharArray())
			if (!seen.add(c))
				return c;
		return '\0';
	}

	// 15. Binary search (returns index or -1)
	static int binarySearch(int[] a, int t) {
		int lo = 0, hi = a.length - 1;
		while (lo <= hi) {
			int mid = lo + (hi - lo) / 2;
			if (a[mid] == t)
				return mid;
			if (a[mid] < t)
				lo = mid + 1;
			else
				hi = mid - 1;
		}
		return -1;
	}

	// 16. Reverse an integer (handles negatives; returns 0 on overflow)
	static int reverseInt(int x) {
		long r = 0;
		while (x != 0) {
			r = r * 10 + x % 10;
			x /= 10;
		}
		return (r > Integer.MAX_VALUE || r < Integer.MIN_VALUE) ? 0 : (int) r;
	}

	// 17. Armstrong number
	static boolean isArmstrong(int n) {
		int t = n, d = String.valueOf(n).length(), s = 0;
		while (t > 0) {
			s += (int) Math.pow(t % 10, d);
			t /= 10;
		}
		return s == n;
	}

	// 18. Merge two sorted arrays
	static int[] mergeSorted(int[] a, int[] b) {
		int[] r = new int[a.length + b.length];
		int i = 0, j = 0, k = 0;
		while (i < a.length && j < b.length)
			r[k++] = a[i] <= b[j] ? a[i++] : b[j++];
		while (i < a.length)
			r[k++] = a[i++];
		while (j < b.length)
			r[k++] = b[j++];
		return r;
	}

	// 19. Move zeros to end (in place, keeps order of non-zeros)
	static void moveZeros(int[] a) {
		int w = 0;
		for (int x : a)
			if (x != 0)
				a[w++] = x;
		while (w < a.length)
			a[w++] = 0;
	}

	// 20. Intersection of two arrays (distinct common elements)
	static int[] intersection(int[] a, int[] b) {
		Set<Integer> setA = new HashSet<>();
		for (int x : a)
			setA.add(x);
		Set<Integer> res = new LinkedHashSet<>();
		for (int x : b)
			if (setA.contains(x))
				res.add(x);
		return res.stream().mapToInt(Integer::intValue).toArray();
	}

	// 21. Rotate array right by k (in place, reversal trick)
	static void rotate(int[] a, int k) {
		if (a.length == 0)
			return;
		k %= a.length;
		reverse(a, 0, a.length - 1);
		reverse(a, 0, k - 1);
		reverse(a, k, a.length - 1);
	}

	private static void reverse(int[] a, int i, int j) {
		while (i < j) {
			int t = a[i];
			a[i++] = a[j];
			a[j--] = t;
		}
	}

	// 22. Longest substring without repeating characters
	static int longestUniqueSubstring(String s) {
		Map<Character, Integer> last = new HashMap<>();
		int best = 0, left = 0;
		for (int right = 0; right < s.length(); right++) {
			char c = s.charAt(right);
			if (last.containsKey(c) && last.get(c) >= left)
				left = last.get(c) + 1;
			last.put(c, right);
			best = Math.max(best, right - left + 1);
		}
		return best;
	}

	// 23. Valid parentheses
	static boolean isValid(String s) {
		Deque<Character> st = new ArrayDeque<>();
		for (char c : s.toCharArray()) {
			if (c == '(' || c == '{' || c == '[')
				st.push(c);
			else {
				if (st.isEmpty())
					return false;
				char o = st.pop();
				if ((c == ')' && o != '(') || (c == '}' && o != '{') || (c == ']' && o != '['))
					return false;
			}
		}
		return st.isEmpty();
	}

	// 24. Merge overlapping intervals
	static int[][] mergeIntervals(int[][] in) {
		int[][] a = in.clone();
		Arrays.sort(a, (x, y) -> Integer.compare(x[0], y[0]));
		List<int[]> out = new ArrayList<>();
		for (int[] cur : a) {
			if (out.isEmpty() || out.get(out.size() - 1)[1] < cur[0])
				out.add(new int[] { cur[0], cur[1] });
			else
				out.get(out.size() - 1)[1] = Math.max(out.get(out.size() - 1)[1], cur[1]);
		}
		return out.toArray(new int[0][]);
	}

	// 25. Majority element (> n/2), Boyer-Moore voting. Assumes one exists.
	static int majority(int[] a) {
		int cand = 0, count = 0;
		for (int x : a) {
			if (count == 0)
				cand = x;
			count += (x == cand) ? 1 : -1;
		}
		return cand;
	}

	// ---------------- self-tests ----------------
	static int passed = 0, failed = 0;

	static void check(String name, Object actual, Object expected) {
		String a = deep(actual), e = deep(expected);
		if (a.equals(e))
			passed++;
		else {
			failed++;
			System.out.println("FAIL " + name + ": got " + a + ", expected " + e);
		}
	}

	static String deep(Object o) {
		if (o instanceof int[])
			return Arrays.toString((int[]) o);
		if (o instanceof int[][])
			return Arrays.deepToString((int[][]) o);
		return String.valueOf(o);
	}

	@SuppressWarnings("serial")
	public static void main(String[] args) {
		check("1", reverseString("hello"), "olleh");
		check("2a", isPalindrome("madam"), true);
		check("2b", isPalindrome("hello"), false);
		check("3a", isAnagram("listen", "silent"), true);
		check("3b", isAnagram("abc", "abd"), false);
		check("4", factorial(5), 120L);
		check("5a", isPrime(29), true);
		check("5b", isPrime(1), false);
		check("5c", isPrime(100), false);
		check("6", fibonacci(8), Arrays.asList(0L, 1L, 1L, 2L, 3L, 5L, 8L, 13L));
		check("7", missingNumber(new int[] { 1, 2, 4, 5 }, 5), 3);
		check("8", minMax(new int[] { 4, -2, 9, 0 }), new int[] { -2, 9 });
		check("9", removeDuplicates(new int[] { 3, 1, 3, 2, 1 }), new int[] { 3, 1, 2 });
		check("10", frequency(new int[] { 1, 2, 1, 3, 2, 1 }), new LinkedHashMap<>(Map.of(1, 3)) {
			{
				clear();
				put(1, 3);
				put(2, 2);
				put(3, 1);
			}
		});
		check("11", twoSum(new int[] { 2, 7, 11, 15 }, 9), new int[] { 0, 1 });
		check("12a", secondLargest(new int[] { 5, 9, 9, 3 }), 5);
		check("12b", secondLargest(new int[] { 7, 7 }), Integer.MIN_VALUE);
		check("13", maxSubArray(new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 }), 6);
		check("14", firstRepeating("abcbad"), 'b');
		check("15a", binarySearch(new int[] { 1, 3, 5, 7, 9 }, 7), 3);
		check("15b", binarySearch(new int[] { 1, 3, 5, 7, 9 }, 4), -1);
		check("16a", reverseInt(123), 321);
		check("16b", reverseInt(-120), -21);
		check("16c", reverseInt(1534236469), 0);
		check("17a", isArmstrong(153), true);
		check("17b", isArmstrong(154), false);
		check("18", mergeSorted(new int[] { 1, 3, 5 }, new int[] { 2, 4, 6, 8 }), new int[] { 1, 2, 3, 4, 5, 6, 8 });
		int[] z = { 0, 1, 0, 3, 12 };
		moveZeros(z);
		check("19", z, new int[] { 1, 3, 12, 0, 0 });
		check("20", intersection(new int[] { 1, 2, 2, 3 }, new int[] { 2, 2, 3, 4 }), new int[] { 2, 3 });
		int[] r = { 1, 2, 3, 4, 5, 6, 7 };
		rotate(r, 3);
		check("21", r, new int[] { 5, 6, 7, 1, 2, 3, 4 });
		check("22a", longestUniqueSubstring("abcabcbb"), 3);
		check("22b", longestUniqueSubstring("pwwkew"), 3);
		check("23a", isValid("{[()]}"), true);
		check("23b", isValid("([)]"), false);
		check("23c", isValid("(("), false);
		check("24", mergeIntervals(new int[][] { { 1, 3 }, { 8, 10 }, { 2, 6 }, { 15, 18 } }),
				new int[][] { { 1, 6 }, { 8, 10 }, { 15, 18 } });
		check("25", majority(new int[] { 2, 2, 1, 1, 1, 2, 2 }), 2);

		System.out.println("Passed: " + passed + ", Failed: " + failed);
	}
}