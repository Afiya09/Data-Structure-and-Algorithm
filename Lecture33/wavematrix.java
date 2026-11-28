//wave print a matrix
package Lecture33;

import java.util.List;
import java.util.ArrayList;

public class wavematrix {
    public static List<Integer> printWaveMatrix(int[][] nums) {
        List<Integer> result = new ArrayList<>();
        // length of column
        int m = nums.length;
        // length of column
        int n = nums[0].length;

        for (int col = 0; col < n; col++) {
            // if col is even print top to bottom
            // if col is odd print bottom to up
            if ((col & 1) == 1) {
                // odd
                for (int row = m - 1; row >= 0; row--) {
                    result.add(nums[row][col]);
                }
            } else {
                // even
                for (int row = 0; row < m; row++) {
                    result.add(nums[row][col]);
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] nums = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        System.out.println(printWaveMatrix(nums));
    }

}
