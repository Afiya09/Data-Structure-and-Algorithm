package Leetcode;
// Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is missing from the array.
// Example 1:Input: nums = [3,0,1] Output: 2
// Example 2: Input: nums = [0,1] Output: 2
public class Leetcode268 {
    public static int missingElement(int[] nums){
        int xorSum = 0;
        for(int n: nums){
            xorSum = xorSum ^ n;
        }
        int n = nums.length;
        for(int i = 0; i <= n; i++ ){
            xorSum = xorSum ^ i;
        }
        return xorSum;
    }

    public static void main(String[] args){
        int[] nums = {3,0,1};
        System.out.println("Output: " + missingElement(nums));

        int[] num = {0,1};
        System.out.println("Output: " + missingElement(num));
    }
    
}
