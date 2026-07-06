import java.util.*;

class TwoSumSolution {
    boolean twoSumExists(int[] arr, int target) {
        for(int i = 0; i < arr.length; i++) {
            for(int j = i+1; j < arr.length; j++) {
                if(arr[i] + arr[j] == target) {
                    return true;
                }
            }
        }
        return false;
    }

    int[] twoSumIndices(int[] arr, int target) {
        for(int i = 0; i < arr.length; i++) {
            for(int j = i+1; j < arr.length; j++) {
                if(arr[i] + arr[j] == target) {
                    return new int[] {i,j};
                }
            }
        }
        return new int[] {};
    }
}

public class TwoSum {
    public static void main(String[] arg) {
        TwoSumSolution sol = new TwoSumSolution();

        int[] arr = { 2, 6, 5, 8, 11 };
        int target = 14;

        // Variant 1
        System.out.println(sol.twoSumExists(arr, target));

        // Variant 2
        int[] res = sol.twoSumIndices(arr, target);
        System.out.println("[" + res[0] + ", " + res[1] + "]");
    }
}