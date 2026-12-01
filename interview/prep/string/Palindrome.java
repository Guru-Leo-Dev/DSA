package interview.prep.string;

class PalindromeSolution {
	boolean isPalindrome(String s) {
		if (s == null)
			return false;

		String c = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
		System.out.println("cleaned : " + c);
		for (int i = 0, j = c.length() - 1; i < j; i++, j--) {
			if (c.charAt(i) != c.charAt(j)) {
				return false;
			}
		}
		return true;
	}
}

public class Palindrome {

	public static void main(String[] args) {
		PalindromeSolution sol = new PalindromeSolution();

		System.out.println("is palindorme : " + sol.isPalindrome("madam"));
		System.out.println("is palindorme : " + sol.isPalindrome("A man, a plan, a canal: Panama"));
		System.out.println("is palindorme : " + sol.isPalindrome("hello"));
		System.out.println("is palindorme : " + sol.isPalindrome(""));
	}
}
