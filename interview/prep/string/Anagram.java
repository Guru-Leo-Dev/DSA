package interview.prep.string;

import java.util.Arrays;

class AnagramSolution {

	boolean isAnagram(String a, String b) {

		if (a == null || b == null)
			return false;

		if (a.length() != b.length())
			return false;

		char[] x = a.toLowerCase().toCharArray();
		char[] y = b.toLowerCase().toCharArray();

		Arrays.sort(y);
		Arrays.sort(x);
		return Arrays.equals(x, y);
	}
}

public class Anagram {

	public static void main(String[] args) {
		AnagramSolution sol = new AnagramSolution();

		System.out.println(sol.isAnagram("listen", "silent"));
		System.out.println(sol.isAnagram("Triangle", "Integral"));
		System.out.println(sol.isAnagram("hello", "world"));
		System.out.println(sol.isAnagram("aab", "abb"));
		System.out.println(sol.isAnagram("", ""));

//		isAnagram("listen", "silent")      ->  true
//		isAnagram("Triangle", "Integral")  ->  true     (ignore case)
//		isAnagram("hello", "world")        ->  false
//		isAnagram("aab", "abb")            ->  false    (same letters, different counts)
//		isAnagram("", "")                  ->  true

	}
}
