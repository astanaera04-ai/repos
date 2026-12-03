package leetcode_tasks.two_pointers;

// LeetCode 125. Valid Palindrome (Easy)
// https://leetcode.com/problems/valid-palindrome/
// Тек әріптер мен цифрларды ескеріп (үлкен/кіші әріп маңызды емес), жол палиндром ба?
// Идея: екі көрсеткіш — басынан және соңынан. Уақыт O(n), жад O(1).
public class ValidPalindrome {
    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            } else if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            } else {
                if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(isPalindrome("race a car"));                     // false
    }
}
