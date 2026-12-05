package Day38;

//Find Single Non-Duplicate Element using Binary Search
//Input: arr =[1,1,2,3,3,4,4]
//Output: 2
//Here, each element appears twice except for 2, which appears only once. Therefore, 2 is the single non-duplicate element in the array.
public class NonDuplicate {
    public static int singleNonDuplicate(int[] nums) {
        int s = 0;
        int e = nums.length - 1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            // single element
            if (s == e) {
                return nums[s];
            }

            int currentValue = nums[mid];
            int prevValue = -1;
            if (mid - 1 >= 0) {
                prevValue = nums[mid - 1];
            }
            int nextValue = -1;
            if (mid + 1 < nums.length) {
                nextValue = nums[mid + 1];
            }

            if (currentValue != prevValue && currentValue != nextValue) {
                return currentValue;
            }

            if (currentValue != prevValue && currentValue == nextValue) {
                int startingIndex = mid;
                if ((startingIndex & 1) == 1) {
                    // odd index
                    // move left
                    e = mid - 1;
                } else {
                    // even index
                    // move right
                    s = mid + 1;
                }

            }

            if (currentValue == prevValue && currentValue != nextValue) {
                int endingIndex = mid;
                if ((endingIndex & 1) == 1) {
                    // odd index
                    // move right
                    s = mid + 1;
                } else {
                    // even index
                    // move right
                    e = mid - 1;
                }

            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = { 1, 1, 2, 3, 3, 4, 4 };
        System.out.println(singleNonDuplicate(nums));
    }

}
