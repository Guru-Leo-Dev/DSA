package array;

import java.util.Arrays;
import java.util.Comparator;

class SecondLargestWordSolution {
	int SecondLargestCount(String s) {
		return Arrays.stream(s.split("\\s+")).map(String::length).distinct().sorted(Comparator.reverseOrder()).skip(1)
				.findFirst()
				.orElse(0);
	}

	String SecondLargestWord(String s) {
		return Arrays.stream(s.split("\\s+")).distinct().sorted(Comparator.comparingInt(String::length).reversed())
				.skip(1).findFirst().orElse(" ");
	}
}

public class SecondLargestWord {

	public static void main(String[] args) {
		String s = "Java is a powerful programming language";
		SecondLargestWordSolution sol = new SecondLargestWordSolution();
		System.out.println(sol.SecondLargestCount(s));
		System.out.println(sol.SecondLargestWord(s));
	}
}
