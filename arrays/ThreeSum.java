import java.util.*;

class ThreeSumSolution {
    boolean ThreeSumExists(int[] arr, int target) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; i < n; i++) {
                for (int k = j + 1; i < n; i++) {
                    if (arr[i] + arr[j] + arr[k] == target) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    Set<List<Integer>> threeSumValues(int[] arr, int target) {
        int n = arr.length;
        Set<List<Integer>> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (arr[i] + arr[j] + arr[k] == target) {
                        int[] triplet = new int [] {arr[i] , arr[j] , arr[k]}; 
                        Arrays.sort(triplet);
                       set.add(Arrays.asList(triplet[0], triplet[1], triplet[2]));
                    }
                }
            }
        }
        return set;

    }
}

public class ThreeSum {
    public static void main(String[] args) {
        ThreeSumSolution sol = new ThreeSumSolution();

        int[] arr = { -1, 0, 1, 2, -1, -4 };
        int target = 0;

        // Variant 1
        System.out.println(sol.ThreeSumExists(arr, target));

        // Variant 2
        Set<List<Integer>>  res = sol.threeSumValues(arr, target);
        for (List<Integer> triplet : res) {
            System.out.println("[" + triplet.get(0) + ", " + triplet.get(1) + ", " + triplet.get(2) +"]");
        }
    }
}
