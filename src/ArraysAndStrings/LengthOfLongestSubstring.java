package ArraysAndStrings;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
*
* Given a string s, find the length of the longest substring without repeating characters.

A substring is a contiguous sequence of characters within a string.
*
* Input: s = "abcabcbb"
Output: 3
* */
public class LengthOfLongestSubstring {

    public static void main(String[] args) {
        String s = "abba";
        System.out.println(lengthOfLongestSubstring(s));
    }
    public static int lengthOfLongestSubstring(String s) {
        int max = 0, start=0, end=0;
        Map<Character, Integer> lastSeenIndex = new HashMap<>();

        for (int i = 0; i < s.length(); i++){
            if(lastSeenIndex.containsKey(s.charAt(i))) {
                max = Math.max(max, end - start);
                end++;
                if(start <= lastSeenIndex.get(s.charAt(i)))
                start = lastSeenIndex.get(s.charAt(i)) + 1;
                lastSeenIndex.put(s.charAt(i), i);
            } else {
                lastSeenIndex.put(s.charAt(i), i);
                end++;
            }
        }
        max = Math.max(max, end - start);
        return max;
    }
}
