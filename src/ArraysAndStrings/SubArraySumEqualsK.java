package ArraysAndStrings;

import java.util.HashMap;
import java.util.Map;

public class SubArraySumEqualsK {
    public static void main(String[] args) {
        int[] nums = new int[]{-1, 1, 0,-1,1};
        int k = 0;

        System.out.println(subarraySum(nums, k));
    }

    public static int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixSumMap = new HashMap<>();
        int[] prefixSum = new int[nums.length];
        int count = 0;


        //Create the HashMap
        int sum =0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            prefixSumMap.put(sum , prefixSumMap.getOrDefault(sum, 0) + 1);
            prefixSum[i] = sum;

        }

        count = prefixSumMap.getOrDefault(k, 0);

        for (int i = 1; i < nums.length; i++ ) {
            prefixSumMap.put(prefixSum[i - 1], prefixSumMap.getOrDefault(prefixSum[i-1], 0) - 1);
            int frequency = prefixSumMap.getOrDefault( k + prefixSum[i - 1], 0);
            if(frequency > 0)
                count = count + frequency;
        }

        return count;
    }
}
