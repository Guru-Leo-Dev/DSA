package interview.prep.number;

class SwapWithoutVariableSolution {

	void swap(int a, int b) {
		a = a + b; // 5 + 9 = 14;
		b = a - b; // 14 - 9 = 5;
		a = a - b; // 14 - 5 = 9;
		System.out.println("a : " + a + " | b : " + b);
	}
}

public class SwapWithoutVariable {
	public static void main(String[] args) {
		SwapWithoutVariableSolution sol = new SwapWithoutVariableSolution();
		sol.swap(5, 9);
	}
}
