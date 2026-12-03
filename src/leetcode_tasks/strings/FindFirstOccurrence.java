package leetcode_tasks.strings;

// LeetCode 28. Find the Index of the First Occurrence in a String (Easy)
// https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
// haystack ішінде needle алғаш кездесетін индекс (жоқ болса -1). indexOf қолданбаймыз.
// Идея: әр мүмкін бастау орнынан таңбаларды салыстырамыз. Уақыт O(n · m).
public class FindFirstOccurrence {
    public static int strStr(String haystack, String needle) {
        for (int start = 0; start + needle.length() <= haystack.length(); start++) {
            int j = 0;
            while (j < needle.length() && haystack.charAt(start + j) == needle.charAt(j)) {
                j++;
            }
            if (j == needle.length()) return start;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(strStr("sadbutsad", "sad"));  // 0
        System.out.println(strStr("leetcode", "leeto")); // -1
    }
}
