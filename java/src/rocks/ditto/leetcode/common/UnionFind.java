package src.rocks.ditto.leetcode.common;

/**
 * 并查集
 * UnionFind，
 * union by size or by rank
 */
public class UnionFind {

    private int[] parents;

    // 秩 树高
    private int[] rank;

    private int length;

    public UnionFind(int length) {
        this.length = length;
        this.parents = new int[length];
        this.rank = new int[length];
        for (int i =0; i< this.length; i++){
            this.parents[i] = i;
            this.rank[i] = 1;
        }
    }

    public int find(int x) {
        if (parents[x] != x) {
            parents[x] = find(parents[x]);
        }
        return parents[x];
    }

    /**
     * union by rank
     * @param x
     * @param y
     */
    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rank[rootX] == rank[rootY]) {
            parents[rootY] = rootX;
            rank[rootX]++;
        } else if (rank[rootX] > rank[rootY]) {
            parents[rootY] = rootX;
        } else {
            parents[rootX] = rootY;
        }
    }

}
