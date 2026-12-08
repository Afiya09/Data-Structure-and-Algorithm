package Day41;

//Suppose you have an infinite sorted array (or list) and you want to search for a specific element in it. Since the array is infinite, you cannot use the traditional binary search algorithm directly because you don't know the bounds of the array. Instead, you can use an unbounded search algorithm to find the range where the target element might be located and then perform a binary search within that range.
public class UnboundedSearch {
    public static int unboundedSearch(int[] arr, int target) {
        // index 0 check
        if (arr[0] == target) {
            return 0;
        }
        int i = 1;
        while (arr[i] <= target) {
            i = i * 2;
        }
        if (arr[i] > target) {
            int s = i / 2;
            int e = i;
            // apply binary search
            while (s <= e) {
                int mid = s + (e - s) / 2;
                if (arr[mid] == target) {
                    return mid;
                } else if (arr[mid] < target) {
                    // move right
                    s = mid + 1;
                } else {
                    e = mid - 1;
                }
            }

        }
        return -1;

    }

    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110, 120, 130, 140, 150, 160, 170, 180, 190 };
        int target = 90;
        System.out.println(unboundedSearch(arr, target));
    }
}
