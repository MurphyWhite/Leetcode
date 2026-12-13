package src.rocks.ditto.leetcode.easy;
/**
 * 1844. 将所有数字用字符替换
 * https://leetcode.cn/problems/replace-all-digits-with-characters/description/?envType=daily-question&envId=2026-12-12
 */
public class ReplaceDigits {

    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for (int i = 1; i < arr.length; i += 2)
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        return new String(arr);
    }
}
