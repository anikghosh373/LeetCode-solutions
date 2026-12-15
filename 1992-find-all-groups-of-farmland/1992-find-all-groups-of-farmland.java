class Solution {
    public int[][] findFarmland(int[][] land) {
        int rows = land.length, cols = land[0].length;
        List<int[]> ans = new ArrayList<>();
        int[] top = new int[cols], right = new int[cols];  // for the field whose left side is column c: its first row and its last column
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (land[r][c] == 1) {  // the left side of a field
                    if (r == 0 || land[r - 1][c] == 0) {  // its top left corner: walk along the top side
                        int c2 = c;
                        while (c2 + 1 < cols && land[r][c2 + 1] == 1) {
                            c2++;
                        }
                        top[c] = r;
                        right[c] = c2;
                    }
                    if (r == rows - 1 || land[r + 1][c] == 0) {  // its bottom left corner
                        ans.add(new int[] {top[c], c, r, right[c]});
                    }
                    c = right[c];  // jump over the field
                }
            }
        }
        return ans.toArray(new int[0][]);
    }
}