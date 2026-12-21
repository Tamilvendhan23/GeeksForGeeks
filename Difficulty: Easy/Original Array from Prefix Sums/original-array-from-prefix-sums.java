class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        ArrayList<Integer> res = new ArrayList<>();
        res.add(presum[0]);
        for (int i = 1; i < presum.length; i++) {
            res.add(presum[i] - presum[i - 1]);
        }
        return res;
    }
}