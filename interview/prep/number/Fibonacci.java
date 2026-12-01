package interview.prep.number;

class FibonacciSolution {
	// this will overflow if n is more that 47
	void printFibonacciv1(int n) {
		int[] nums = new int[n];
		for (int i = 0; i < n; i++) {
			if (i == 1)
				nums[i] = 1;
			if (i > 1) {
				nums[i] = nums[i - 1] + nums[i - 2];
			}
			System.out.print(nums[i] + " ");
		}
		System.out.println();
	}

	void printFibonacci(int n) {
		long a = 0, b = 1;
		for (int i = 0; i < n; i++) {
			System.out.print(a + " ");
			long next = Math.addExact(a, b);
			a = b;
			b = next;
		}
		System.out.println();
	}

	int printFibonacciWithRercurssion(int n) {
		if (n == 0)
			return 0;
		if (n == 1)
			return 1;
		return printFibonacciWithRercurssion(n - 1) + printFibonacciWithRercurssion(n - 2);
	}
}

public class Fibonacci {
	public static void main(String[] args) {
		FibonacciSolution sol = new FibonacciSolution();

		sol.printFibonacci(1);
		sol.printFibonacci(5);
		sol.printFibonacci(10);
		sol.printFibonacci(0);
	}
}
