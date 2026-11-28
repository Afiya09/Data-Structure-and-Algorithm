package ArrayProblemPart5;
import java.util.Arrays;

public class Reversearray {
    public static int[] reverseArray(int[] nums){
        int n = nums.length;
        int i=0;
        int j = n-1;
        while(i<j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,7,8,9,6,5,4};
        System.out.println(Arrays.toString(reverseArray(nums)));
    }
    
}

//timecomplexity: O(n)

//space complexity:O(1)
