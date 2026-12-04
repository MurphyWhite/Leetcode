package src.rocks.ditto.leetcode.easy;

/**
 * 3884. 双端字符匹配
 * FirstMatchingIndex
 * https://leetcode.cn/problems/first-matching-character-from-both-ends/description/?envType=daily-question&envId=2026-12-04
 */
public class FirstMatchingIndex {

    public int firstMatchingIndex(String s) {
        if (s == null || s.length() == 0) {
            return -1;
        }
        int left = 0;
        int right = s.length() - 1;
        while (left <= right) {
            if (s.charAt(left) == s.charAt(right)) {
                return left;
            }
            left++;
            right--;
        }
        return -1;
    }
    
    public static void main(String[] args) {
        FirstMatchingIndex firstMatchingIndex = new FirstMatchingIndex();
        System.out.println(firstMatchingIndex.firstMatchingIndex("abca"));
        System.out.println(firstMatchingIndex.firstMatchingIndex("abc"));
        System.out.println(firstMatchingIndex.firstMatchingIndex("a"));
        System.out.println(firstMatchingIndex.firstMatchingIndex(""));
    }
}
