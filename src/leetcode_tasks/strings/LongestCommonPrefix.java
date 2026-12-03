package leetcode_tasks.strings;

// LeetCode 14. Longest Common Prefix (Easy)
// https://leetcode.com/problems/longest-common-prefix/
// Барлық сөздерге ортақ ең ұзын префикс.
// Идея: бірінші сөзді префикс деп аламыз да, әр сөзге сәйкес келгенше қысқартамыз.
public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }

    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"flower", "flow", "flight"})); // fl
        System.out.println(longestCommonPrefix(new String[]{"dog", "racecar", "car"}));    // "" (бос жол)
    }
}
