// 867. Transpose Matrix
// Given a 2D integer array matrix, return the transpose of matrix.The transpose of a matrix is the matrix flipped over its main diagonal, switching the matrix's row and column indices.
// Example 1:
// Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
// Output: [[1,4,7],[2,5,8],[3,6,9]]
package Leetcode;
import java.util.Arrays;
public class Leetcode867 {
    public static int[][] transposeMatrix(int[][] nums){
        //length of row
        int row = nums.length;
        //length of col
        int col = nums[0].length;
        //length of new row
        int newRow = col;
        //length of newCol
        int newCol = row;
        int[][] ans = new int[newRow][newCol];

        for(int i = 0; i < newRow; i++){
            for(int j = 0; j < newCol; j++){
                ans[i][j] = nums[j][i];
            }
        }
        return ans;
    }
    public static void main(String[] args){
        int[][] nums = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println("Output: "+ Arrays.deepToString(transposeMatrix(nums)));
    }
}


