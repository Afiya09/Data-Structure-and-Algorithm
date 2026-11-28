//print the sum of each column in 2d array
package Lecture33;

import java.util.ArrayList;
import java.util.List;

public class EachColumn {
    public static List<Integer> sumOfEachColumn(int[][] nums) {
        List<Integer> result = new ArrayList<>();
        // length of row
        int m = nums.length;
        // length of column
        int n = nums[0].length;
        for (int col = 0; col < n; col++) {
            int sum = 0;
            for (int row = 0; row < m; row++) {
                sum += nums[row][col];
            }
            result.add(sum);
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] nums = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        System.out.println(sumOfEachColumn(nums));

    }

}
