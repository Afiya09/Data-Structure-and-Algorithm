package BinarySearchquestions;

public class TotalNoOccurrence {
    public static int totalNoOccurrence(int[] arr, int target){
        int lowerBoundIndex = LowerBound.lowerBound(arr, target);
        int upperBoundIndex = UpperBound.upperBound(arr, target);
        if(lowerBoundIndex == -1 || upperBoundIndex == -1){
            return 0;
        }
        return upperBoundIndex - lowerBoundIndex;
    }

    public static void main(String[] args){
        int[] arr = {1,1,2,2,2,2,3};
        int target = 2;
        int ans = totalNoOccurrence(arr,target);
        System.out.println("The total number of occurrences of " + target + " is: " + ans);
    }

    
}
