package leetcode_tasks.sliding_window;

import java.util.HashMap;
import java.util.Map;

// LeetCode 3. Longest Substring Without Repeating Characters (Medium)
// https://leetcode.com/problems/longest-substring-without-repeating-characters/
// Қайталанатын таңбасы жоқ ең ұзын ішкі жолдың ұзындығы.
// Идея: жылжымалы терезе. Әр таңбаның соңғы индексін сақтаймыз, қайталанса терезенің басын жылжытамыз.
// Уақыт O(n), жад O(k), k — әліпбидің өлшемі.
public class LongestSubstringWithoutRepeating {
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        int start = 0;
        int best = 0;
        for (int end = 0; end < s.length(); end++) {
            char c = s.charAt(end);
            if (lastIndex.containsKey(c) && lastIndex.get(c) >= start) {
                start = lastIndex.get(c) + 1;
            }
            lastIndex.put(c, end);
            best = Math.max(best, end - start + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(lengthOfLongestSubstring("pwwkew"));   // 3
    }
}
