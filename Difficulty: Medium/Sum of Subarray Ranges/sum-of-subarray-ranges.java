class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        return (int) (sumMax(arr, n) - sumMin(arr, n));
    }

    private long sumMax(int[] a, int n) {
        int[] left = new int[n], right = new int[n];
        int[] st = new int[n];
        int top = -1;
        for (int i = 0; i < n; i++) {
            while (top >= 0 && a[st[top]] <= a[i]) top--;
            left[i] = top < 0 ? i + 1 : i - st[top];
            st[++top] = i;
        }
        top = -1;
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && a[st[top]] < a[i]) top--;
            right[i] = top < 0 ? n - i : st[top] - i;
            st[++top] = i;
        }
        long s = 0;
        for (int i = 0; i < n; i++) s += (long) a[i] * left[i] * right[i];
        return s;
    }

    private long sumMin(int[] a, int n) {
        int[] left = new int[n], right = new int[n];
        int[] st = new int[n];
        int top = -1;
        for (int i = 0; i < n; i++) {
            while (top >= 0 && a[st[top]] >= a[i]) top--;
            left[i] = top < 0 ? i + 1 : i - st[top];
            st[++top] = i;
        }
        top = -1;
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && a[st[top]] > a[i]) top--;
            right[i] = top < 0 ? n - i : st[top] - i;
            st[++top] = i;
        }
        long s = 0;
        for (int i = 0; i < n; i++) s += (long) a[i] * left[i] * right[i];
        return s;
    }
}