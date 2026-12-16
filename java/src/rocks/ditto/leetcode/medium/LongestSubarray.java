package src.rocks.ditto.leetcode.medium;

/**
 * 3738. 替换至多一个元素后最长非递减子数组
 * LongestSubarray
 */
public class LongestSubarray {

    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return 1;
        }

        int[] suf = new int[n];
        suf[n - 1] = 1;
        int ans = 2;
        for (int i = n - 2; i > 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suf[i] = suf[i + 1] + 1;
                ans = Math.max(ans, suf[i] + 1); // 把 nums[i-1] 拼在 suf[i] 前面
            } else {
                suf[i] = 1;
            }
        }

        int pre = 1;
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, pre + 1 + suf[i + 1]); // 替换 nums[i]
            }
            if (nums[i - 1] <= nums[i]) {
                pre++;
                ans = Math.max(ans, pre + 1); // 把 nums[i+1] 拼在 pre 后面
            } else {
                pre = 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        LongestSubarray longestSubarray = new LongestSubarray();
        int[] nums = {2, 2, 2, 2, 2}; // 示例输入
        int result = longestSubarray.longestSubarray(nums);
        System.out.println(result); // 输出结果
    }
}
