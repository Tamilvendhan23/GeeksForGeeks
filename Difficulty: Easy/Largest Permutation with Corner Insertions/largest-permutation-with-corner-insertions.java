class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        for (int x : arr) {
            if (dq.isEmpty() || x >= dq.peekFirst()) {
                dq.addFirst(x);
            } else {
                dq.addLast(x);
            }
        }
        return new ArrayList<>(dq);
    }
}