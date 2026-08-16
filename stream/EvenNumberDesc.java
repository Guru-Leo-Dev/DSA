package stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Util {
	boolean isPrime(int n) {
		if (n <= 1) {
			return false;
		}
		if (n == 2) {
			return true;
		}

		if (n % 2 == 0) {
			return false;
		}

		for (int i = 3; i * i <= n; i += 2) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}
}
public class EvenNumberDesc {
	public static void main(String[] arg) {

		Util util = new Util();

		int[] numbers = { 4, 7, 2, 9, 12, 15, 18, 21, 24 };

		List.of(Arrays.stream(numbers).boxed().filter(a -> a % 2 == 0).sorted(Comparator.reverseOrder()).toArray())
				.forEach(System.out::println);

		List<String> words = List.of("apple", "banana", "kiwi", "orange", "grapes", "pear", "mango", "watermelon",
				"watermeloo");

		int count = words.stream().map(a -> a.length()).sorted(Comparator.reverseOrder()).skip(1).findFirst().get();

		String word = words.stream().distinct().sorted(Comparator.comparingInt(String::length).reversed()).skip(1)
				.findFirst()
				.orElse("");

		int secondLargestWpordCount = words.stream().map(String::length).distinct().sorted(Comparator.reverseOrder())
				.skip(1).findFirst().get();

		String secondLargestWord = words.stream().filter(a -> a.length() == secondLargestWpordCount).findFirst().get();

		String secondLongestWord = words.stream().collect(Collectors.groupingBy(String::length)).entrySet().stream()
				.sorted(Map.Entry.<Integer, List<String>>comparingByKey().reversed()).skip(1).findFirst()
				.map(a -> a.getValue().get(0)).get();

		Map<Integer, List<String>> map = words.stream().sorted(Comparator.comparingInt(String::length).reversed())
				.collect(Collectors.groupingBy(String::length));
		System.out.println("count - " + count + " word -> " + word);
		System.out.println("count - " + secondLargestWpordCount + " word -> " + secondLargestWord
				+ " secondLongestWord -> " + secondLongestWord);

		map.entrySet().forEach(System.out::println);

		List<String> names = List.of("Alice", "Bob", "Charlie", "David", "Alice", "Bob", "Eve", "Frank", "George");

		names.stream().distinct().collect(Collectors.groupingBy(String::length)).entrySet()
				.forEach(System.out::println);

		List<Integer> nums = List.of(2, 3, 4, 5, 6, 7, 8, 9, 10);

		nums.stream().collect(Collectors.partitioningBy(a -> util.isPrime(a))).entrySet().forEach(System.out::println);

		words = List.of("java", "stream", "api", "lambda", "java", "collector", "stream", "optional");
		
//		words.stream().collect(Collectors.groupingBy());

	}
}
