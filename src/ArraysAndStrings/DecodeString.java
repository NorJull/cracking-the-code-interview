package ArraysAndStrings;

import java.util.Objects;
import java.util.Stack;

/*
* Problem
Given an encoded string s, return its decoded string.

The encoding follows this rule:

k[encoded_string]

Where the encoded_string inside the square brackets must be repeated exactly k times.

The encoded string may contain nested encodings.
Example 1
Input: s = "3[a]2[bc]"
Output: "aaabcbc"
*
* Example 2
Input: s = "3[a2[c]]"
Output: "accaccacc"
* */
public class DecodeString {
    public static void main(String[] args) {
        System.out.println(decodeString("2[abc]3[cd]ef"));

    }
    public static String decodeString(String s) {
        StringBuilder sb = new StringBuilder();
        Stack<String> auxStack  =  new Stack<String>();
        Stack<String> stack = new Stack<String>();

        for(int i = 0; i < s.length(); i++ ) {
            sb.setLength(0);
            if(s.charAt(i) == ']') {
                while(!"[".equals(stack.peek())) {
                    auxStack.push(stack.pop());
                }
                while(!auxStack.isEmpty()) {
                    sb.append(auxStack.pop());
                }
                //Pop the [ opening before multiplying the current string by k
                stack.pop();
                int k = Integer.parseInt(stack.pop());
                String current = sb.toString();
                stack.push(current.repeat(k));
            } else {
                if(Character.isDigit(s.charAt(i))) {
                    while(Character.isDigit(s.charAt(i))) {
                        sb.append(s.charAt(i));
                        i++;
                    }
                    stack.push(sb.toString());
                    i--;
                    continue;
                }
                stack.push(	String.valueOf(s.charAt(i)));
            }
        }
        sb.setLength(0);
        while(!stack.isEmpty()) {
            auxStack.push(stack.pop());
        }
        while(!auxStack.isEmpty()) {
            sb.append(auxStack.pop());
        }

        return sb.toString();
    }
}
