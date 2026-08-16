package string;

class MaximumLengthSubstringSolution {
	public int maximumLengthSubstring(String s) {
		int left = 0;
		int result = 0;
		// Stores how many times each character appears
		int[] count = new int[26];
		for (int right = 0; right < s.length(); right++) {
			// Current character
			char current = s.charAt(right);
			// Increase its count
			count[current - 'a']++;
			// If current character appears more than 2 times,
			// move left until it becomes valid again
			while (count[current - 'a'] > 2) {
				char leftCharacter = s.charAt(left);
				count[leftCharacter - 'a']--;
				left++;
			}
			// Current substring is valid
			int currentLength = right - left + 1;
			// Keep the biggest length found
			result = Math.max(currentLength, result);
		}
		return result;
	}
}
public class MaximumLengthSubstring {
	public static void main(String[] args) {
		MaximumLengthSubstringSolution sol = new MaximumLengthSubstringSolution();

		System.out.println(sol.maximumLengthSubstring("bcbbbcba"));
	}
}
