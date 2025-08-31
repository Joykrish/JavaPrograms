package easy.leetcode.java;
import java.util.HashSet;
public class LeetCode409LongestPalindrome {
public static void main(String[] args) {
	String s = "abccccdd";
	System.out.println(longestPalindrome(s));
}




    public static int longestPalindrome(String s) {
        HashSet<Character> set = new HashSet<>();
        int length = 0;

        for (char c : s.toCharArray()) {
            if (set.contains(c)) {
                set.remove(c);
                length = length + 2;
            } else {
                set.add(c);
            }
        }

        // If there's at least one odd character, we can place it in the center
        if (!set.isEmpty()) {
            length += 1;
        }

        return length;
    }
}


