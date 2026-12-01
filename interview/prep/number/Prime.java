package interview.prep.number;

class PrimeSolution {
	boolean isPrime(int n) {
		if (n < 2)
			return false;
		if (n == 2)
			return true;
		for (int i = 3; i < n; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}
}

public class Prime {
	public static void main(String[] args) {
		PrimeSolution sol = new PrimeSolution();
		System.out.println(sol.isPrime(2));
		System.out.println(sol.isPrime(17));
		System.out.println(sol.isPrime(1));
		System.out.println(sol.isPrime(0));
		System.out.println(sol.isPrime(-7));
		System.out.println(sol.isPrime(100));
	}
}
