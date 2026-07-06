import java.util.*;

class ReversePairsSolution {
    int team(int[] arr, int n) {
        int pairs = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if((long) arr[i] > 2L * arr[j]) {
                    pairs++;
                }
            }
        }
        return pairs;
    }
}

public class ReversePairs {
    public static void main(String[] arg) {
        int[] a = { 4, 1, 2, 3, 1 };
        int n = 5;
        ReversePairsSolution sol = new ReversePairsSolution();
        int cnt = sol.team(a, n);
        System.out.println("The number of reverse pair is: " + cnt);
    }
}
