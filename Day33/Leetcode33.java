//33. Search in Rotated Sorted Array
// Given the array nums after the possible rotation and an integer target, return the index of target if it is in nums, or -1 if it is not in nums.
// You must write an algorithm with O(log n) runtime complexity.
// Example 1:Input: nums = [4,5,6,7,0,1,2], target = 0
// Output: 4
// Example 2:Input: nums = [4,5,6,7,0,1,2], target = 3
// Output: -1
// Example 3:Input: nums = [1], target = 0
// Output: -1
package Day33;

public class Leetcode33 {
    static int findPivotIndex(int[] nums) {
        int n = nums.length;
        int s = 0;
        int e = n - 1;
        int ans = -1;

        // if array is already sorted
        if (nums[s] < nums[e]) {
            return -1;
        }

        // binary logic
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (nums[mid] <= nums[n - 1]) {
                // it means that the mid is int L2
                // move left
                e = mid - 1;
            } else {
                // it means that the mid is in L1
                ans = mid;
                // move right
                s = mid + 1;
            }
        }
        return ans;
    }

    static int binarySearch(int[] nums, int s, int e, int target) {
        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                // move left
                e = mid - 1;
            } else {
                // move right
                s = mid + 1;
            }

        }
        return -1;
    }

    public static int search(int[] nums, int target) {
        int n = nums.length;
        int pivotIndex = findPivotIndex(nums);
        if (pivotIndex == -1) {
            int ans = binarySearch(nums, 0, n - 1, target);
            return ans;
        } else {
            int startArray1 = 0;
            int endArray1 = pivotIndex;
            if (target >= nums[startArray1] && target <= nums[endArray1]) {
                int ans = binarySearch(nums, startArray1, endArray1, target);
                return ans;
            }

            int startArray2 = pivotIndex + 1;
            int endArray2 = n - 1;
            if (target >= nums[startArray2] && target <= nums[endArray2]) {
                int ans = binarySearch(nums, startArray2, endArray2, target);
                return ans;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = { 1 };
        int target = 0;
        int result = search(nums, target);
        System.out.println(result);

    }

}
