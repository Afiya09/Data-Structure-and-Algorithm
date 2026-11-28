// Missing Elements from an array of duplicates
package ArrayProblemPart5;
import java.util.ArrayList;
import java.util.List;
public class MissingElements {
    public static List<Integer> findDisappearedNumber(int[] nums){
        List<Integer> ans = new ArrayList<>();
        //marking 
        int n = nums.length;
        for(int  i = 0 ; i<n; i++){
            int value = Math.abs(nums[i]);
            int position = value-1;
            //mark the position
            if(nums[position] > 0 ){
                nums[position] = -nums[position];
            }
        }

        for(int i = 0 ;i<n ; i++){
            if(nums[i]> 0 ){
                int valueAtThis = i+1;
                ans.add(valueAtThis);
            }
        }
        return ans;

    }
    public static void main (String[] args){
        int[] nums = {14,10,7,14,1,8,1,12,11,1,5,14,1,5};
        System.out.println(findDisappearedNumber(nums));
    }
    
}

//time complexity: O(n)
//spacecomplexity: O(1)
