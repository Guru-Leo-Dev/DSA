import java.util.*;

class LongestConsecutiveSequenceSolution {
    int longestConsecutive(int[] arr) {
        if(arr.length == 0) {
            return 0;
        }
        int seq = 1;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int cnt = 1;
            int current = arr[i];
            while (linearSearch(arr, current + 1)) {
                cnt++;
                current++;
            }
            seq = Math.max(cnt, seq);
        }
        return seq;
    }

    boolean linearSearch(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) {
                return true;
            }
        }
        return false;
    }
}

public class LongestConsecutiveSequence {
    public static void main(String[] arg) {
        // Input array of integers
        int[] a = { 1, 1, 1, 2, 2, 2, 3, 3, 4, 100, 100, 101, 101, 102 };
        // int[] a = { 100, 4, 200, 1, 3, 2 };
        // int[] a = {100, 4, 200, 1, 3, 2, 104, 101, 102, 103, 105};

        // Create an instance of Solution class
        LongestConsecutiveSequenceSolution solution = new LongestConsecutiveSequenceSolution();

        // Call the function and store the result
        int ans = solution.longestConsecutive(a);

        // Output the result
        System.out.println("The longest consecutive sequence is " + ans);
    }
}
