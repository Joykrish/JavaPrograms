package easy.leetcode.java;

public class LeetCode459RepeatedSubStringPattern {
public static void main(String[] args) {
	
	
	String input=  "abcabcabc"; 
	System.out.println(repeatedSubstringPattern(input));
}




    public static boolean repeatedSubstringPattern(String s) {
        int len = s.length();

        for (int i = 1; i <= len / 2; i++) {
            if (len % i == 0) {
                String part = s.substring(0, i);
                StringBuilder sb = new StringBuilder();

                for (int j = 0; j < len / i; j++) {
                    sb.append(part);
                }

                if (sb.toString().equals(s)) {
                    return true;
                }
            }
        }

        return false;
    }
    
    
    public static boolean repeatedSubstringPatternTwo(String s) {
        String doubled = s + s;
        String trimmed = doubled.substring(1, doubled.length() - 1);
        return trimmed.contains(s);
    
}
}
