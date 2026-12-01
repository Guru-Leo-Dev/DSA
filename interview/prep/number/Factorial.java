package interview.prep.number;

class FactorialSolution {

	long getFactorialUsingRecursion(int n) {
		if (n < 0)
			throw new IllegalArgumentException("n must be >= 0");

		if (n == 0 || n == 1)
			return 1;
		return n * getFactorialUsingRecursion(n - 1);
	}

	long getFactorial(int n) {
		if (n < 0)
			throw new IllegalArgumentException("n must be >= 0");

		long f = 1;
		for (int i = 1; i <= n; i++) {
			f = f * i;
		}
		return f;
	}
}

public class Factorial {

	public static void main(String[] args) {
		FactorialSolution sol = new FactorialSolution();

		System.out.println(sol.getFactorialUsingRecursion(0));
		System.out.println(sol.getFactorialUsingRecursion(5));
		System.out.println(sol.getFactorialUsingRecursion(10));
		System.out.println(sol.getFactorialUsingRecursion(20));
		// System.out.println(sol.getFactorial(21));
	}
}
