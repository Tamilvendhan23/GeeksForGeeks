import java.util.*;

class Solution {
    public int minSubsets(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int max = 0;
        for (int x : arr) {
            int c = freq.merge(x, 1, Integer::sum);
            if (c > max) max = c;
        }
        return max;
    }
}