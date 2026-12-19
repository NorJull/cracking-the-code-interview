package ArraysAndStrings;
/*
*Given a string s, return the longest palindromic substring in s.

A palindrome is a sequence of characters that reads the same forward and backward.

A substring must be contiguous.

If multiple palindromic substrings have the same maximum length, you may return any of them.
Example 1
Input: s = "babad"
Output: "bab"
*
- 1 <= s.length() <= 1000
- s consists of English letters and digits.
- Characters are case-sensitive.
- Return the actual substring, not its length.
* */
public class LongestPalindrome {
    public static void main(String[] args) {
        System.out.println(longestPalindrome("forgeeksskeegfor"));
    }
    public static String longestPalindrome(String s) {
        int start = 0, end = 0;
        int left, right;
        boolean evenFlag = false;

        for(int i = 0; i < s.length() - 1; i++) {

            if(evenFlag) {
                i--;
                left = i;
                right = i + 1;
            } else {
                left = i;
                right = i;
            }

            while(s.charAt(left) == s.charAt(right)) {
                if(right - left + 1 > end - start + 1) {
                    end = right;
                    start = left;
                }

                if(left - 1 >= 0 && right + 1 < s.length()) {
                    left--;
                    right++;
                } else {
                    break;
                }
            }

            evenFlag = evenFlag ? false : s.charAt(i) == s.charAt(i + 1);
        }

        return s.substring(start, end + 1);
    }
}
