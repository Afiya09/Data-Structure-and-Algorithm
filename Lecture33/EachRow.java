//print the sum of each row in a 2D Array
package Lecture33;

import java.util.ArrayList;
import java.util.List;

public class EachRow {
    public static List<Integer> sumOfEachRow(int[][] nums) {
        List<Integer> result = new ArrayList<>();
        // length of row
        int m = nums.length;
        // length of column
        int n = nums[0].length;
        for (int i = 0; i < m; i++) {
            int sum = 0;
            for (int j = 0; j < n; j++) {
                sum += nums[i][j];
            }
            result.add(sum);

        }
        return result;
    }

    public static void main(String[] args) {
        int[][] nums = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        System.out.println(sumOfEachRow(nums));
    }
}
