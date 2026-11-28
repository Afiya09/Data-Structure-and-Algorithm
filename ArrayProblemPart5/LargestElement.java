package ArrayProblemPart5;

public class LargestElement {
    public static int findLargestElement(int[] nums){
        int n = nums.length;
        int max = nums[0];
        for(int i =1; i<n; i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }
        return max;

    }

    public static void main(String[] args) {
        int[] nums = {45,23,78,98,1,56};
        System.out.println(findLargestElement(nums));
    }
    
}

//time complexity: O(n)
//space complexity:O(1)
