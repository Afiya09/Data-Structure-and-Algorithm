//Pivot Index of rotated Array
//input: nums = [4,5,6,7,0,1,2]
//output: 3
package BinarySearchquestions;

public class PivotIndex {
    public static int pivotIndex(int[] nums){
        int n = nums.length;
        int s = 0;
        int e = n-1;
        int ans = -1;
        if(nums[s]<nums[e]){
            return -1;
        }
        //binary search logic
        while(s <= e){
            int mid = s+(e-s)/2;
            if(nums[mid] <= nums[e]){
                e = mid - 1;
            }
            else{
                //nums[mid] > nums[e]
                ans = mid;
                s = mid+1;
            }
        }
        return ans;
    }

    public static void main(String[] args){
        int[] nums = {4,5,6,7,0,1,2};
        System.out.println(pivotIndex(nums));
    }
    
}
