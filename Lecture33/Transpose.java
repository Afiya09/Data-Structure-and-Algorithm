//transpose of matrix
package Lecture33;

import java.util.Arrays;

public class Transpose {
    public static int[][] transpose(int[][] nums) {
        int row = nums.length;
        int col = nums[0].length;
        int[][] ans = new int[col][row];
        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                ans[i][j] = nums[j][i];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[][] nums = { { 1, 2, 3 }, { 4, 5, 6 } };
        System.out.println(Arrays.deepToString(transpose(nums)));
    }

}
