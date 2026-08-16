package random;

class SmallestDivisableDightSolution {
	int getNumber(int n, int t) {

		while (true) {
//		for (int count = n; count > 0; count++) {
			int product = 1;
			int digit = 0;
			int temp = n;
			while (temp > 0) {
				digit = temp % 10;
				product *= digit;
				temp /= 10;
			}

			if (product % t == 0) {
				return n;
			}
			n++;
		}

//		 while (true) {
//	            int product = 1;
//	            int temp = n;
//
//	            while (temp > 0) {
//	                product *= temp % 10;
//	                temp /= 10;
//	            }
//
//	            if (product % t == 0) {
//	                return n;
//	            }
//
//	            n++;
//	        }
	}
}
public class SmallestDivisableDight {

	public static void main(String[] args) {

		SmallestDivisableDightSolution sol = new SmallestDivisableDightSolution();

//		System.out.println(sol.getNumber(10, 2));
//		System.out.println(sol.getNumber(15, 3));
//		System.out.println(sol.getNumber(3, 6));
//		System.out.println(sol.getNumber(21, 3));
		System.out.println(sol.getNumber(1, 6));
	}
}
