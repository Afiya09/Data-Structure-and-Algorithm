package BinarySearchquestions;
//You are given an integer mountain array arr of length n where the values increase to a peak element and then decrease.
//Return the index of the peak element.
//Your task is to solve it in O(log(n)) time complexity.
//Example 1: Input: arr = [0,1,0] Output: 1

public class PeakIndex {
    public static int peakIndex(int[] arr){
        int n = arr.length;
        int s = 0;
        int e = n-1;
        int ans = -1;
        while(s<=e){
            int mid = s+(e-s)/2;
            if(arr[mid]<arr[mid+1]){
                //move right
                s = mid+1;
            }
            else{
                ans = mid;
                //move left
                e = mid-1;
            }
        }
        return ans;
    }

    public static void main(String[] args){
        int[] arr = {0,2,5,3,1};
        System.out.println(peakIndex(arr));
    }
    
}
