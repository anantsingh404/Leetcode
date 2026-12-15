class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (land[i][j] == 1) {
                    int r = i;
                    int c = j;

                    // Expand down to bottom edge of this rectangle
                    while (r + 1 < n && land[r + 1][j] == 1) {
                        r++;
                    }

                    // Expand right to right edge of this rectangle
                    while (c + 1 < m && land[i][c + 1] == 1) {
                        c++;
                    }

                    // Mark the entire rectangle as visited
                    for (int row = i; row <= r; row++) {
                        for (int col = j; col <= c; col++) {
                            land[row][col] = 0;
                        }
                    }

                    ans.add(new int[]{i, j, r, c});

                    // Jump past the right edge on the current row
                    j = c;
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}