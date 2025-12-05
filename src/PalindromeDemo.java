/**
 * Palindrome Problems
 *
 * 1) Check if a given string is a palindrome (ignore non-alphanumeric and case).
 *    Example: "A man, a plan, a canal: Panama" -> true
 *
 * 2) Check if an integer is a palindrome without converting to string.
 *    Example: 121 -> true, -121 -> false
 *
 * 3) Find the longest palindromic substring in a given string.
 *    Example: "babad" -> "bab" or "aba"
 */
public class PalindromeDemo{
    public static void main(String[] args){
        // Examples / quick demo
        String s1 = "A man, a plan, a canal: Panama";
        System.out.println("isPalindromeString(\"" + s1 + "\"): " + isPalindromeString(s1));

        int n1 = 121;
        int n2 = -121;
        System.out.println("isPalindromeNumber(" + n1 + "): " + isPalindromeNumber(n1));
        System.out.println("isPalindromeNumber(" + n2 + "): " + isPalindromeNumber(n2));

        String s2 = "babad";
        System.out.println("longestPalindromeSubstring(\"" + s2 + "\"): " + longestPalindromeSubstring(s2));
    }

    // Problem 1: Check if a string is palindrome (ignore non-alphanumeric and case)
    public static boolean isPalindromeString(String s){
        if(s == null) return false;
        int i = 0, j = s.length() - 1;
        while(i < j){
            char ci = s.charAt(i);
            char cj = s.charAt(j);
            if(!Character.isLetterOrDigit(ci)) { i++; continue; }
            if(!Character.isLetterOrDigit(cj)) { j--; continue; }
            if(Character.toLowerCase(ci) != Character.toLowerCase(cj)) return false;
            i++; j--;
        }
        return true;
    }

    // Problem 2: Check if an integer is a palindrome without converting to string
    public static boolean isPalindromeNumber(int x){
        if(x < 0) return false;
        if(x >= 0 && x < 10) return true;
        int original = x;
        int reversed = 0;
        while(x != 0){
            int digit = x % 10;
            // guard against overflow (not likely for typical ints here, but safe)
            if(reversed > (Integer.MAX_VALUE - digit) / 10) return false;
            reversed = reversed * 10 + digit;
            x /= 10;
        }
        return original == reversed;
    }

    // Problem 3: Longest palindromic substring (expand around center)
    public static String longestPalindromeSubstring(String s){
        if(s == null || s.length() < 1) return "";
        int start = 0, end = 0;
        for(int i = 0; i < s.length(); i++){
            int len1 = expandAroundCenter(s, i, i);       // odd
            int len2 = expandAroundCenter(s, i, i + 1);   // even
            int len = Math.max(len1, len2);
            if(len > end - start + 1){
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    private static int expandAroundCenter(String s, int left, int right){
        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--; right++;
        }
        return right - left - 1; // length of palindrome
    }
}
