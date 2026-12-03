# LeetCode — Java

Тақырыптарға бөлінген LeetCode есептері. Әр файлда: есептің нөмірі мен сілтемесі, қысқа шарты,
шешу идеясы, күрделілігі және мысалдармен `main`.

| Тақырып | Есептер |
|---|---|
| [arrays](arrays) | [26. Remove Duplicates from Sorted Array](arrays/RemoveDuplicatesFromSortedArray.java) · [27. Remove Element](arrays/RemoveElement.java) · [88. Merge Sorted Array](arrays/MergeSortedArray.java) |
| [hashing](hashing) | [1. Two Sum](hashing/TwoSum.java) · [242. Valid Anagram](hashing/ValidAnagram.java) · [49. Group Anagrams](hashing/GroupAnagrams.java) |
| [two_pointers](two_pointers) | [125. Valid Palindrome](two_pointers/ValidPalindrome.java) · [167. Two Sum II](two_pointers/TwoSumII.java) · [11. Container With Most Water](two_pointers/ContainerWithMostWater.java) |
| [sliding_window](sliding_window) | [3. Longest Substring Without Repeating Characters](sliding_window/LongestSubstringWithoutRepeating.java) · [209. Minimum Size Subarray Sum](sliding_window/MinimumSizeSubarraySum.java) · [643. Maximum Average Subarray I](sliding_window/MaximumAverageSubarray.java) |
| [stack](stack) | [20. Valid Parentheses](stack/ValidParentheses.java) · [155. Min Stack](stack/MinStack.java) · [739. Daily Temperatures](stack/DailyTemperatures.java) |
| [binary_search](binary_search) | [704. Binary Search](binary_search/BinarySearch.java) · [35. Search Insert Position](binary_search/SearchInsertPosition.java) · [33. Search in Rotated Sorted Array](binary_search/SearchInRotatedSortedArray.java) |
| [linked_list](linked_list) | [206. Reverse Linked List](linked_list/ReverseLinkedList.java) · [21. Merge Two Sorted Lists](linked_list/MergeTwoSortedLists.java) · [141. Linked List Cycle](linked_list/LinkedListCycle.java) |
| [trees](trees) | [104. Maximum Depth of Binary Tree](trees/MaximumDepthOfBinaryTree.java) · [226. Invert Binary Tree](trees/InvertBinaryTree.java) · [102. Binary Tree Level Order Traversal](trees/BinaryTreeLevelOrderTraversal.java) |
| [dynamic_programming](dynamic_programming) | [70. Climbing Stairs](dynamic_programming/ClimbingStairs.java) · [198. House Robber](dynamic_programming/HouseRobber.java) · [53. Maximum Subarray](dynamic_programming/MaximumSubarray.java) |
| [strings](strings) | [14. Longest Common Prefix](strings/LongestCommonPrefix.java) · [58. Length of Last Word](strings/LengthOfLastWord.java) · [28. Find the Index of the First Occurrence in a String](strings/FindFirstOccurrence.java) |

Бұрыннан бар есептер (осы папканың түбірінде): 66. Plus One · 121. Best Time to Buy and Sell Stock · 228. Summary Ranges.

## Іске қосу

```bash
javac -d out -sourcepath src src/leetcode_tasks/stack/*.java
java -cp out leetcode_tasks.stack.DailyTemperatures
```
