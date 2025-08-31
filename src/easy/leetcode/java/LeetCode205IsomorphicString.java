package easy.leetcode.java;
import java.util.HashMap;
public class LeetCode205IsomorphicString {
	public static void main(String[] args) {
		System.out.println(isIsomorphic("egg","add"));
	}

	
	    public static boolean isIsomorphic(String s, String t) {
	        if (s.length() != t.length()) return false;

	        HashMap<Character, Character> mapS = new HashMap<>();
	        HashMap<Character, Character> mapT = new HashMap<>();

	        for (int i = 0; i < s.length(); i++) {
	            char ch1 = s.charAt(i);
	            char ch2 = t.charAt(i);

	            // Check forward mapping from s to t
	            if (mapS.containsKey(ch1)) {
	                if (mapS.get(ch1) != ch2) return false;
	            } else {
	                mapS.put(ch1, ch2);
	            }

	            // Check reverse mapping from t to s (to ensure one-to-one)
	            if (mapT.containsKey(ch2)) {
	                if (mapT.get(ch2) != ch1) return false;
	            } else {
	                mapT.put(ch2, ch1);
	            }
	        }

	        return true;
	    }
	}


