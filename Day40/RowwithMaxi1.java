package Day40;

/*Input : mat = [[0,0,0,1],[0,0,1,1],[0,1,1,1],[1,1,1,1]]
Output : 3 */
public class RowwithMaxi1 {
    static int getFirstOcc(int[][] mat, int row) {
        int totalCol = mat[0].length;
        int ans = -1;

        // if row doesn't contain any 1's
        if (mat[row][totalCol - 1] == 0) {
            return -1;
        } else {
            int s = 0;
            int e = totalCol - 1;
            while (s <= e) {
                int mid = s + (e - s) / 2;
                if (mat[row][mid] == 0) {
                    // move right
                    s = mid + 1;
                } else {
                    // store ans
                    ans = mid;
                    // move left
                    e = mid - 1;
                }
            }
        }
        return ans;
    }

    public static int rowWithMax1s(int[][] mat) {
        int totalRow = mat.length;
        int totalCol = mat[0].length;
        int max = 0;
        int rowIndex = -1;

        for (int row = 0; row < totalRow; row++) {
            int firstOcc = getFirstOcc(mat, row);
            // count
            int count = totalCol - firstOcc;
            // maximum count
            if (count > max) {
                rowIndex = row;
                max = count;
            }
        }
        return rowIndex;
    }

    public static void main(String[] args) {
        int[][] mat = { { 0, 0, 0, 1 }, { 0, 0, 1, 1 }, { 0, 1, 1, 1 }, { 1, 1, 1, 1 } };
        System.out.println(rowWithMax1s(mat));
    }

}
