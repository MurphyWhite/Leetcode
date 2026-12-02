package src.rocks.ditto.leetcode.medium;

import java.util.HashMap;
/***
 * 1202. 交换字符串中的元素
 * https://leetcode.cn/problems/smallest-string-with-swaps/?envType=daily-question&envId=2026-12-02
 * 
 */
import java.util.List;
import java.util.PriorityQueue;

public class SmallestStringWithSwaps {

    private class UnionFind {
        private int[] parent;
        private int[] rank;

        UnionFind(int length) {
            parent = new int[length];
            rank = new int[length];

            for (int i = 0; i < length; i++) {
                parent[i] = i;
                rank[i] = 1;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);

            if (rootX == rootY) {
                return;
            }

            if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }


    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        
        if (pairs.size()==0) {
            return s;
        }

        int length = s.length();
        UnionFind find = new UnionFind(length);

        // process pairs, conduct a union find set
        for (List<Integer> pair : pairs){
            find.union(pair.get(0), pair.get(1));
        }

        HashMap<Integer, PriorityQueue<Character>> queueMap = new HashMap<>(length);
        // conduct priority queue
        for (int i = 0; i < length; i++) {
            int root = find.find(i);
            queueMap.computeIfAbsent(root, value -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        // regenerate the string
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int root = find.find(i);
            result.append(queueMap.get(root).poll());
        }
        return result.toString();
    }

    
}
