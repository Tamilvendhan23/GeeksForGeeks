class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        long total = countAtMost(arr, r) - countAtMost(arr, l - 1);
        return (int) total;
    }

    private long countAtMost(int[] arr, int limit) {
        long count = 0;
        long len = 0;

        for (int num : arr) {
            if (num <= limit) {
                len++;
            } else {
                count += len * (len + 1) / 2;
                len = 0;
            }
        }

        count += len * (len + 1) / 2;
        return count;
    }
}