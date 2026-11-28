// 53. Maximum Subarray
//Given an integer array nums, find the subarray with the largest sum, and return its sum.
//Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
//Output: 6
//Explanation: The subarray [4,-1,2,1] has the largest sum 6.

package Leetcode;

public class Leetcode53 {
    public static int maxSubarray(int[] nums){
        int sum = 0;
        int maxiSum  = Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            //update sum
            sum += nums[i];
            maxiSum = Math.max(maxiSum, sum);
            if(sum < 0){
                sum = 0;
            }
        }
        return maxiSum;
    }

    public static void main(String[] args){
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(maxSubarray(nums));
    }
    
}
