// 54. Spiral Matrix
// Given an m x n matrix, return all elements of the matrix in spiral order.
// Example 1:
// Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
// Output: [1,2,3,6,9,8,7,4,5]
package Leetcode;
import java.util.List;
import java.util.ArrayList;
public class Leetcode54 {
    public static List<Integer> spiralMatrix(int[][] matrix){
        List<Integer> result = new ArrayList<>();
        //length of row
        int m = matrix.length;
        //length of column
        int n = matrix[0].length;
        int startRow = 0;
        int endRow = m-1;
        int startCol = 0;
        int endCol = n-1;
        //start row- left to right
        //end col - topt o bottom
        //end row - right to left
        //end col - bottom to up
        while(startRow <= endRow && startCol <= endCol){
            for(int col = startCol; col<= endCol; col++){
                result.add(matrix[startRow][col]);
            }
            startRow++;
            for(int row = startRow; row<= endRow; row++){
                result.add(matrix[row][endCol]);
            }
            endCol--;
            for(int col = endCol; col>= startCol; col--){
                result.add(matrix[endRow][col]);
            }
            endRow--;
            for(int row = endRow; row>= startRow; row--){
                result.add(matrix[row][startCol]);
            }
            startCol++;
        }
        return result;

    }

    public static void main(String[] args){
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(spiralMatrix(matrix));

    }
    
}
