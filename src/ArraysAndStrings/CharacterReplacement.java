package ArraysAndStrings;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/*
Problem
You are given a string s consisting of uppercase English letters and an integer k.

You can replace any character in the string with any other uppercase English letter.
You can perform this operation at most k times.

Return the length of the longest contiguous substring containing only identical characters
that you can obtain after performing these operations.

Constraints
- (1 < s.length < 10^5)
- (0 < k < s.length<)
- s contains only uppercase English letters (A-Z).
- Replacements are optional; you don't need to use all k operations.
- The substring must be contiguous.

Example 1
Input: s = "ABAB", k = 2
Output: 4

* */
public class CharacterReplacement {

    public static void main(String[] args) {
        System.out.println(characterReplacement("BA", 0));
    }

    public static int characterReplacement(String s, int k) {
        Set<Character> upperCaseCharacters = new HashSet<>();
        int longest = 0, left, right, replacementCount;

        for(int i = 0; i < s.length(); i++) {
            upperCaseCharacters.add(s.charAt(i));
        }

        for(char chosenLetter : upperCaseCharacters) {
            left = 0;
            right = - 1;
            replacementCount = 0;
            while (right < s.length() - 1) {
                if(s.charAt(right + 1) == chosenLetter) {
                    right++;
                } else if (replacementCount < k) {
                    right++;
                    replacementCount++;
                } else if (s.charAt(left) != chosenLetter) {
                    left++;
                    replacementCount--;
                } else {
                    left++;
                }
                longest = Math.max(longest, right - left + 1);
            }
        }

        return longest;
    }

}
