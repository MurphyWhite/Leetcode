package src.rocks.ditto.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * 1992. 找到所有的农场组
 * https://leetcode.cn/problems/find-all-groups-of-farmland/description/?envType=daily-question&envId=2026-12-15
 * FindFarmland
 */
public class FindFarmland {

    public int[][] findFarmland(int[][] land) {
        List<int[]> result = new ArrayList<>();
        int m = land.length;
        int n = land[0].length;
        int[][] visited = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1 && visited[i][j] == 0) {
                    int x1 = i;
                    int y1 = j;
                    int x2 = i;
                    int y2 = j;

                    // Find the bottom-right corner of the farmland
                    while (x2 + 1 < m && land[x2 + 1][j] == 1) {
                        x2++;
                    }
                    while (y2 + 1 < n && land[i][y2 + 1] == 1) {
                        y2++;
                    }

                    // Mark the farmland as visited
                    for (int x = x1; x <= x2; x++) {
                        for (int y = y1; y <= y2; y++) {
                            visited[x][y] = 1;
                        }
                    }

                    result.add(new int[]{x1, y1, x2, y2});
                }
            }
        }

        return (int[][]) result.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        FindFarmland findFarmland = new FindFarmland();
        int[][] land = {
                {1, 0, 0},
                {0, 1, 1},
                {0, 1, 1}
        };
        int[][] result = findFarmland.findFarmland(land);
        for (int[] farmland : result) {
            System.out.println("[" + farmland[0] + ", " + farmland[1] + ", " + farmland[2] + ", " + farmland[3] + "]");
        }
    }
}
