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
        if (s.length() == 1) {
            return 0;
        }

        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) == s.charAt(j)) {
                return i;
            }
            i++;
            j--;
        }
        if (i == j) {
            return i;
        } else {
            return -1;
        }
    }

}
