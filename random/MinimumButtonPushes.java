package random;

class MinimumButtonPushesSolution {
	int minimumPushes(String word) {
		int count = 0;
		int length = word.length();
		int times = 1;
		for (int i = 1; i <= length; i++) {
			count = count + (1 * times);
			if (i % 8 == 0) {
				times++;
			}
		}
		return count;
	}
}

public class MinimumButtonPushes {

	public static void main(String[] args) {
		MinimumButtonPushesSolution sol = new MinimumButtonPushesSolution();
		System.out.println(sol.minimumPushes("abcde"));
		System.out.println("--------------------------");
		System.out.println(sol.minimumPushes("xycdefghij"));
		System.out.println("--------------------------");
		System.out.println(sol.minimumPushes("abhrlngxyjkezwcm"));
		System.out.println("--------------------------");
		System.out.println(sol.minimumPushes("acolkxjbizfmhnrdq"));
	}
}
