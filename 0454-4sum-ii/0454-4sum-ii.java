import java.util.HashMap;
import java.util.Map;

class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Integer, Integer> pairSumCounts = new HashMap<>();

        for (int a : nums1) {
            for (int b : nums2) {
                int sum = a + b;
                pairSumCounts.put(sum, pairSumCounts.getOrDefault(sum, 0) + 1);
            }
        }

        int tupleCount = 0;
        for (int c : nums3) {
            for (int d : nums4) {
                int complement = -(c + d);
                tupleCount += pairSumCounts.getOrDefault(complement, 0);
            }
        }

        return tupleCount;
    }
}