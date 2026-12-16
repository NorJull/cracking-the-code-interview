package ArraysAndStrings;

import java.util.*;

/*
* Problem
Given an array of intervals where intervals[i] = [start, end],
merge all overlapping intervals and return an array of non-overlapping intervals that covers all the original intervals.

The input intervals are not necessarily sorted.
Example 1
Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
* Constraints
- 1 <= intervals.length <= 10,000
- intervals[i].length == 2
- 0 <= start <= end <= 10,000
- Duplicate intervals are allowed.
- You may modify the input array.
*
* */
public class MergeIntervals {

    public static void main(String[] args) {
        int[][] intervals = {{7, 10}, {1, 3}, {4, 8}, {2, 3}};
        System.out.println(Arrays.deepToString(merge(intervals)));
    }

    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        int[] current ={intervals[0][0], intervals[0][1]};
        Set<List<Integer>> result = new HashSet<>();


        for(int i = 1; i < intervals.length; i++) {
            if(intervals[i][0] <= current[1]) {
                current[1] = Math.max(intervals[i][1], current[1]);
            } else {
                result.add(List.of(current[0], current[1]));
                current[0] = intervals[i][0];
                current[1] = intervals[i][1];
            }
        }
        result.add(List.of(current[0], current[1]));

        return result.stream()
                .map(list -> new int[]{list.get(0), list.get(1)})
                .toArray(int[][]::new);

    }
}
