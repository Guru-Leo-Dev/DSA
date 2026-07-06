import java.util.*;

class MajorityElementBy3Solution {
    List<Integer> majorityElementTwo(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > n / 3) {
                list.add(entry.getKey());
            }
        }
        return list;
    }
}

public class MajorityElementBy3 {
    public static void main(String[] arg) {
        int[] arr = { 11, 33, 33, 11, 33, 11 };

        MajorityElementBy3Solution sol = new MajorityElementBy3Solution();
        List<Integer> ans = sol.majorityElementTwo(arr);

        System.out.print("The majority elements are: ");
        for (int it : ans) {
            System.out.print(it + " ");
        }
        System.out.println();
    }
}
