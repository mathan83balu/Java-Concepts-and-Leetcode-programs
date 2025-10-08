package leetcodeprograms;

public class Longestsubstring {

	
	
	public int lengthOfLongestSubstring(String s) {
        String window = "";  // current substring window
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // If character already exists in window, cut the window
            if (window.indexOf(c) != -1) {
                // Remove everything up to and including first occurrence of c
                window = window.substring(window.indexOf(c) + 1);
            }

            // Add current character to window
            window += c;

            // Update max length
            maxLen = Math.max(maxLen, window.length());
        }
        return maxLen;
    }

    public static void main(String[] args) {
        Longestsubstring obj = new Longestsubstring();

        System.out.println(obj.lengthOfLongestSubstring("aaaa"));      // 1
        System.out.println(obj.lengthOfLongestSubstring("abcabcbb"));  // 3
        System.out.println(obj.lengthOfLongestSubstring("pwwkew"));    // 3
        System.out.println(obj.lengthOfLongestSubstring(" "));         // 1
    }
	}