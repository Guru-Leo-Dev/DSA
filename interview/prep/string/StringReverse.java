package interview.prep.string;

class StringReverseSolution {
	/**
	 * runs in 0 of n2 eact time the string gets copied in new object for each
	 * append, best is stringbuilder or char array
	 */
	String reverseUsingString(String s) {
		if (s == null)
			return null;

		String r = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			r += s.charAt(i);
		}
		return r;
	}

	String reverseUsingStringBuilder(String s) {
		if (s == null)
			return null;

		StringBuilder sb = new StringBuilder(s);

		return sb.reverse().toString();
	}

	String reverse(String s) {
		if (s == null)
			return null;

		char[] a = s.toCharArray();

		for (int i = 0, j = s.length() - 1; i < j; i++, j--) {
			char t = a[i];
			a[i] = a[j];
			a[j] = t;

		}

		return new String(a);
	}
}

public class StringReverse {

	public static void main(String[] args) {

		StringReverseSolution sol = new StringReverseSolution();
		System.out.println(sol.reverse("interview"));
		System.out.println(sol.reverse("a"));
		System.out.println(sol.reverse(""));

	}
}
