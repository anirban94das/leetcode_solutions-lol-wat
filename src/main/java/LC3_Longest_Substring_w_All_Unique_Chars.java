import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 */
class LC3_Longest_Substring_w_All_Unique_Chars {
    //LC: 3. Longest Substring Without Repeating Characters

    public int lengthOfLongestSubstring(String inputString) {
        char[] charArray = inputString.toCharArray();
        Map<Character, Integer> lastSeenIndex = new HashMap<>();
        int start = 0;
        int end = 0;
        int length = inputString.length();
        while (end < length ) {
            char ch = inputString.charAt(end);


        }
        return 0;
    }
}
