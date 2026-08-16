package array;

import java.util.Arrays;
import java.util.stream.IntStream;

class MergeSortedArraySolution {
	int[] mergeArray(int[] arr1, int arr2[]) {
		int n = arr1.length;
		int m = arr2.length;
		int[] result = new int[m + n];

		int i = 0;
		int j = 0;
		int k = 0;
		while (i < n && j < m) {
			if (arr1[i] < arr2[j]) {
				result[k++] = arr1[i++];
			} else {
				result[k++] = arr2[j++];
			}
		}

		while (i < n) {
			result[k++] = arr1[i++];
		}

		while (j < m) {
			result[k++] = arr2[j++];
		}

		return result;
	}

	int[] mergeArrayWithStream(int[] arr1, int[] arr2) {
		return IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2)).sorted().toArray();
	}
}

public class MergeSortedArray {
	public static void main(String[] args) {

		int[] arr1 = { 1, 3, 5, 7 };
		int[] arr2 = { 2, 4, 6, 8 };

		MergeSortedArraySolution sol = new MergeSortedArraySolution();

		int[] result = sol.mergeArray(arr1, arr2);

		Arrays.stream(result).forEach(System.out::println);
		System.out.println("----------------------------------");
		Arrays.stream(sol.mergeArrayWithStream(arr1, arr2)).forEach(System.out::println);
	}
}

