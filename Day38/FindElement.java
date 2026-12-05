package Day38;

//Find an Element in a nearly sorted array elements can be swapped with adjacent elements
//Input: n=5 arr =[3,5,10,9,11] k=10
//Output: 2
public class FindElement {
    public static int findElementInNearlySortedArray(int[] arr, int n, int k) {
        int s = 0;
        int e = n - 1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (arr[mid] == k) {
                return mid;
            }
            if (mid - 1 >= 0 && arr[mid - 1] == k) {
                return mid - 1;
            }
            if (mid + 1 < n && arr[mid + 1] == k) {
                return mid + 1;
            }

            if (arr[mid] > k) {
                // move left
                e = mid - 2;
            } else {
                // move right
                s = mid + 2;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int n = 5;
        int[] arr = { 3, 5, 10, 9, 11 };
        int k = 10;

        System.out.println(findElementInNearlySortedArray(arr, n, k));
    }
}
