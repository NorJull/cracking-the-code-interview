package ArraysAndStrings;
/*
* Focus: String parsing, state management, integer overflow and boundary conditions.
Problem statement
Implement the myAtoi(String s) method, which converts a string into a 32-bit signed integer.

The algorithm must follow these rules in order:
1. Whitespace: Ignore leading spaces (' ').
2. Sign: Read an optional + or -. Assume positive if neither is present.
3. Conversion: Read consecutive digits until a non-digit character is encountered or the end of the string is reached. If no digits are read, return 0.
4. Overflow: Clamp the result to the 32-bit signed integer range:
   - Minimum: −2147483648
   - Maximum: 2147483647
5. Return the resulting integer.
Examples
Input	Expected output
"""42"""	42
"""   -042"""	-42
"""1337c0d3"""	1337
"""0-1"""	0
"""words and 987"""	0
"""4193 with words"""	4193
"""91283472332"""	2147483647
"""-91283472332"""	-2147483648
* */
public class Atoi {
    public static void main(String[] args) {
        String s = "   ";
        System.out.println(myAtoi(s));
    }

    public static int myAtoi(String s) {
        int result = 0, i = 0, TEN = 10;
        boolean isNegative = false;
        if(s.isBlank())
            return result;

        //Traverse the leading spaces
        for(; i < s.length(); i++) {
            char current = s.charAt(i);
            if(current != ' ') {
                break;
            }
        }
        //Determine the sign
        if(s.charAt(i) == '-') {
            isNegative = true;
            i++;
        } else  if(s.charAt(i) == '+') {
            i++;
        }

            for(; i < s.length(); i++) {
            char current = s.charAt(i);

            if(Character.isDigit(current)) {
                if(result > Integer.MAX_VALUE/TEN) {
                    return isNegative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                } else if (result == Integer.MAX_VALUE/TEN && Character.getNumericValue(current) > 7) {
                    return isNegative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                }
                result = result * TEN + Character.getNumericValue(current);
            } else {
                return isNegative ? result * -1 : result;
            }
        }

        return isNegative ? result * -1 : result;
    }
}
