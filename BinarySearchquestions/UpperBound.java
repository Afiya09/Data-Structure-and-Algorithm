package BinarySearchquestions;

public class UpperBound {
    public static int upperBound(int[] arr, int target){
        int n = arr.length;
        int s = 0;
        int e = n-1;
        int ans = -1;
        while(s<=e){
            int mid = s+(e-s)/2;
            if(arr[mid]<= target){
                s = mid+1;
            }
            else{
                ans = mid;
                e = mid-1;
            }
        }
        return ans;
    }

    public static void main(String[] args){
        int[] arr = {1,1,2,2,2,2,3};
        int target = 2;
        int ans = upperBound(arr,target);
        System.out.println("The upper bound of " + target + " is at index: " + ans);
    }
    
}
