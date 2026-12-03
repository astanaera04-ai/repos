package leetcode_tasks.strings;

// LeetCode 58. Length of Last Word (Easy)
// https://leetcode.com/problems/length-of-last-word/
// Жолдағы соңғы сөздің ұзындығы (соңында бос орындар болуы мүмкін).
// Идея: соңынан бос орындарды өткізіп, кейін әріптерді санаймыз. Уақыт O(n), жад O(1).
public class LengthOfLastWord {
    public static int lengthOfLastWord(String s) {
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') i--;
        int length = 0;
        while (i >= 0 && s.charAt(i) != ' ') {
            length++;
            i--;
        }
        return length;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLastWord("Hello World"));                 // 5
        System.out.println(lengthOfLastWord("   fly me   to   the moon  ")); // 4
    }
}
