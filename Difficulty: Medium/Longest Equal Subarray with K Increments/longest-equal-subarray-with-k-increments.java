import java.util.*;

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        Deque<Integer> dq = new ArrayDeque<>(); // indices, values decreasing
        long sum = 0;
        int l = 0, best = 0;

        for (int r = 0; r < n; r++) {
            sum += arr[r];
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[r]) dq.pollLast();
            dq.addLast(r);

            while ((long) arr[dq.peekFirst()] * (r - l + 1) - sum > k) {
                sum -= arr[l];
                if (dq.peekFirst() == l) dq.pollFirst();
                l++;
            }
            best = Math.max(best, r - l + 1);
        }
        return best;
    }
}