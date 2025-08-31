package easy.leetcode.java;

import java.util.HashMap;

public class Leetcode383ransomNote {
	
	public static void main(String[] args) {
		String ransomNote = "aa", magazine = "ab";
		System.out.println(canConstruct(ransomNote,magazine));
		System.out.println(canConstructTwo(ransomNote,magazine));
	}



    public static boolean canConstruct(String ransomNote, String magazine) {
        int[] letters = new int[26];  // To count frequency of each letter in magazine

        // Count each letter in magazine
        for (char c : magazine.toCharArray()) {
            letters[c - 'a']++;
        }

        // Decrease count for each letter used in ransomNote
        for (char c : ransomNote.toCharArray()) {
            if (letters[c - 'a'] == 0) {
                return false;  // Letter not available
            }
            letters[c - 'a']--;
        }

        return true;  // All letters are available
    }
    
    
    
        public static boolean canConstructTwo(String ransomNote, String magazine) {
            HashMap<Character, Integer> map = new HashMap<>();

            // Count frequency of each character in magazine
            for (char c : magazine.toCharArray()) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }

            // Check if ransomNote can be constructed
            for (char c : ransomNote.toCharArray()) {
                if (!map.containsKey(c) || map.get(c) == 0) {
                    return false;  // Letter not available or already used
                }
                map.put(c, map.get(c) - 1);  // Use the letter
            }

            return true;
        }
    }


