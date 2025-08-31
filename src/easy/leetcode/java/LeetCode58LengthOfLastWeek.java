package easy.leetcode.java;

public class LeetCode58LengthOfLastWeek {
	public static void main(String[] args) {
		String s = "   fly me   to   the moon  ";
		System.out.println(lastWordCount(s));

	}

	public static int lastWordCount(String s) {

		int count = 0;
		boolean isSpace = false;

		for (int i = s.length()-1; i >= 0; i--) {

			if (s.charAt(i) == ' ' && isSpace) {
				break;
			}

			else if (s.charAt(i) != ' ') {
				count++;
				isSpace = true;
			}

		}
		return count;

	}

}
