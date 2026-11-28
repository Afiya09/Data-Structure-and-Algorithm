package ArrayProblemPart5;
public class EvenorOdd{
    public static int[] countEvenOrOdd(int[] nums){
        int countEven = 0;
        int countOdd  = 0;
        int n = nums.length;
        for(int i = 0; i<n ; i++){
            if(nums[i] %2==0){
                countEven ++;
            }
            else{
                countOdd++;
            }
        }
        return new int[]{countEven, countOdd};
    }

    public static void main(String[] args) {
        int[] nums = {0,1,2,3,0,4,5,6,7,8,9,97,84,51,62,30};
        int[] ans = countEvenOrOdd(nums);
        System.out.println("The Even number are: "+ans[0]);
        System.out.println("The Odd number are: "+ans[1]);
    }
}

//time complexity: O(n)
//space complexity:O(1)