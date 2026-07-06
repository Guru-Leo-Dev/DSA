import java.util.*;

class MajorityElementSolution {
    // Function to find the majority element in an array
    public int majorityElement(int[] nums) {
        // Size of the given array
        int n = nums.length;
        // Iterate through each element of the array
        for (int i = 0; i < n; i++) {
            // Counter to count occurrences of nums[i]
            int cnt = 0;
            // Count the frequency of nums[i] in the array
            for (int j = 0; j < n; j++) {
                if (nums[j] == nums[i]) {
                    cnt++;
                }
            }
            // Check if frequency of nums[i] is greater than n/2
            if (cnt > (n / 2)) {
                // Return the majority element
                return nums[i];
            }
        }
        // Return -1 if no majority element is found
        return -1;
    }

    // Function to find the majority element in an array
    public int majorityElementV2(int[] nums) {

        // Size of the given array
        int n = nums.length;

        // Hash map to store element counts
        HashMap<Integer, Integer> map = new HashMap<>();

        // Count occurrences of each element
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        /*
         * Iterate through the map to
         * find the majority element
         */
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > n / 2) {
                return entry.getKey();
            }
        }

        // Return -1 if no majority element is found
        return -1;
    }
}

public class MajorityElement {
    public static void main(String[] arg) {

        int[] arr = { 2, 2, 1, 1, 1, 2, 2 };

        // Create an instance of Solution class
        MajorityElementSolution sol = new MajorityElementSolution();

        int ans = sol.majorityElement(arr);

        // Print the majority element found
        System.out.println("The majority element is: " + ans);

    }
}
