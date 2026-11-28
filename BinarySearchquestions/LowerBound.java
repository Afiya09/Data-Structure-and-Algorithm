package BinarySearchquestions;

public class LowerBound {
    public static int lowerBound(int[] arr, int target){
        int n = arr.length;
        int s = 0;
        int e = n-1;
        int ans = -1;
        while(s<=e){
            int mid = s+(e-s)/2;
            if(arr[mid] >= target){
                ans = mid;
                e = mid-1;
            }else{
                s = mid+1;
            }
            
        }
        return ans;
    }
    
    public static void main(String[] args){
        int[] arr = {1,1,2,2,2,2,3};
        int target = 2;
        int ans = lowerBound(arr,target);
        System.out.println("The lower bound of " + target + " is at index: " + ans);

    }
}
