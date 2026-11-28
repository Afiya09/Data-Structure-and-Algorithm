// Find the pivot index of rotated array
//Input: nums=[4,5,6,7,0,1,2]
//Output: 3
package Day33;

public class PivotIndex {
    public static int findPivotIndex(int[] nums) {
        int n = nums.length;
        int s = 0;
        int e = n - 1;
        int ans = -1;
        // if array is sorted
        if (nums[s] < nums[e]) {
            return -1;
        }
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (nums[mid] <= nums[n - 1]) {
                // move left
                e = mid - 1;
            } else {
                ans = mid;
                // move right
                s = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        // int[] nums = { 4, 5, 6, 7, 0, 1, 2 };
        int[] nums = { 1, 2, 3, 4, 5 };
        int result = findPivotIndex(nums);
        System.out.println(result);

    }

}
