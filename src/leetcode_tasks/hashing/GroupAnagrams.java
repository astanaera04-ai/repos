package leetcode_tasks.hashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// LeetCode 49. Group Anagrams (Medium)
// https://leetcode.com/problems/group-anagrams/
// Анаграмма сөздерді топтарға бөлу.
// Идея: сөздің әріптерін сұрыптасақ, барлық анаграммаларда бірдей кілт шығады.
// Уақыт O(n · k log k), мұнда k — сөздің ұзындығы.
public class GroupAnagrams {
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : strs) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(strs)); // [[eat, tea, ate], [tan, nat], [bat]] (реті басқа болуы мүмкін)
    }
}
