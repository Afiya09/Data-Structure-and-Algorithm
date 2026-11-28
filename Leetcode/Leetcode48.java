// 48. Rotate Image
// You are given an n x n 2D matrix representing an image, rotate the image by 90 degrees (clockwise).You have to rotate the image in-place, which means you have to modify the input 2D matrix directly. DO NOT allocate another 2D matrix and do the rotation.
// Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
// Output: [[7,4,1],[8,5,2],[9,6,3]]
package Leetcode;

public class Leetcode48 {
    public static void rotateImage(int[][] nums){
        //transpose of matrix
        // row reverse
        //length of row
        int m = nums.length;
        //length of col
        int n = nums[0].length;
        for(int i = 0; i<m; i++){
            for(int j = i+1; j<n ; j++){
                int temp = nums[i][j];
                nums[i][j]= nums[j][i];
                nums[j][i] = temp; 
            }
        }

        // row reverse
        for(int i = 0 ; i< m; i++){
            int startcol = 0;
            int endcol = n-1;
            while(startcol<= endcol){
                int temp = nums[i][startcol];
                nums[i][startcol] = nums[i][endcol];
                nums[i][endcol] = temp;
                startcol++;
                endcol--;
            }
        }
        for(int i = 0; i <m;i++){
            for(int j = 0; j<n;j++){
                System.out.print(nums[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        int[][] nums = {{1,2,3},{4,5,6},{7,8,9}};
        rotateImage(nums);
    }
    
}
