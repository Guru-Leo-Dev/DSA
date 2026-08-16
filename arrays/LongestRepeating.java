package array;

import java.util.Arrays;

class LongestRepeatingSolution {

	int getCountOfRepeating(String word) {
		int result = 1;
		int count = 1;
		char a = word.charAt(0);
		for (int i = 1; i < word.length(); i++) {
			if (a == word.charAt(i)) {
				count++;
			} else {
				a = word.charAt(i);
				count = 1;
			}
			result = Math.max(count, result);
		}
		return result;
	}
	int[] longestRepeating(String word, String queryChars, int[] queryIndicies) {
		int length = queryIndicies.length;
		int[] result = new int[length];
		StringBuilder sb = new StringBuilder(word);
		int ptr = 0;
		for (int i = 0; i < length; i++) {
			sb.setCharAt(queryIndicies[i], queryChars.charAt(ptr));
			result[i] = getCountOfRepeating(sb.toString());
			ptr++;
			System.out.println(" || " + sb.toString() + " || " + result[i]);
		}
		return result;
	}
}
public class LongestRepeating {

	public static void main(String[] arg) {
//		String word = "babacc";
//		String queryChars = "bcb";
//		int[] queryIndicies = { 1, 3, 3 };
		String word = "abyzz";
		String queryChars = "aa";
		int[] queryIndicies = { 1, 2 };
		LongestRepeatingSolution sol = new LongestRepeatingSolution();
		System.out.println(Arrays.toString(sol.longestRepeating(word, queryChars, queryIndicies)));
	}
}
