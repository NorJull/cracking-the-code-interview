package ArraysAndStrings;

import java.util.*;
/*
* Problem
Given an array of strings strs, group all the anagrams together. You may return the groups in any order.

An anagram is a word formed by rearranging the letters of another word, using every original letter exactly once.
Example 1
Input: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]

Output: [["eat","tea","ate"],["tan","nat"],["bat"]]
* */
public class GroupAnagrams {
    public static void main(String[] args) {
        String[] strs = {"aab", "aba", "baa", "abb", "bab"};
        System.out.println(groupAnagrams(strs));
    }

    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramGroups = new HashMap<>();
        String keyWithFrequencies;

        for (String str : strs) {
            keyWithFrequencies = charFrequencies(str);
            anagramGroups.computeIfAbsent(keyWithFrequencies, s -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(anagramGroups.values());
    }

    public static String charFrequencies(String s) {
        int[] freq = new int[26];
        for(int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < freq.length; i++) {
            sb.append(freq[i]).append((char) ('a' + i));
        }
        return sb.toString();
    }

}
