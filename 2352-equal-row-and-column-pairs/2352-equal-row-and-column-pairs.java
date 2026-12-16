class Solution {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String row = "";

            for (int j = 0; j < n; j++) {
                row += grid[i][j] + ",";
            }

            map.put(row, map.getOrDefault(row, 0) + 1);
        }

        int count = 0;

        for (int j = 0; j < n; j++) {
            String col = "";

            for (int i = 0; i < n; i++) {
                col += grid[i][j] + ",";
            }

            count += map.getOrDefault(col, 0);
        }

        return count;
    }
}