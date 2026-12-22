package src.rocks.ditto.leetcode.easy;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.PriorityQueue;

/**
 * 3545. 不同字符数量最多为 K 时的最少删除数
 * http://leetcode.cn/problems/minimum-deletions-for-at-most-k-distinct-characters/description/?envType=daily-question&envId=2026-12-22
 */
public class MinDeletion {

    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int freq : map.values()) {
            pq.offer(freq);
        }
        int deletions = 0;
        int deleteCount = map.size() - k;
        for (int i = 0; i < deleteCount; i++) {
            if (!pq.isEmpty()) {
                deletions += pq.poll();
            }
        }
        return deletions;
    }

    public int minDeletion2(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        Arrays.sort(freq);
        int ans = 0;
        for (int i = 0; i < 26 - k; i++) {
            ans += freq[i];
        }
        return ans;
    }

}
