import java.util.Arrays;

class Solution {
    public int minTime(int[] times) {
        int n = times.length;
        Arrays.sort(times);
        if (n == 1) return times[0];
        long total = 0;
        int i = n - 1;
        while (i > 2) {
            long opt1 = (long) times[0] + 2L * times[1] + times[i];
            long opt2 = 2L * times[0] + times[i] + times[i - 1];
            total += Math.min(opt1, opt2);
            i -= 2;
        }
        if (i == 2) total += times[0] + times[1] + times[2];
        else if (i == 1) total += times[1];
        else total += times[0];
        return (int) total;
    }
}