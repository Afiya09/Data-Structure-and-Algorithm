//Input: arr = [12,34,67,90] k=2
//output: 113
package Day35;

public class BookAllocationProblem {

    static boolean isPossible(int[] arr, int k, int mid) {
        int n = arr.length;
        int studentCount = 1;
        int pageLength = 0;
        for (int i = 0; i < n; i++) {
            if (pageLength + arr[i] <= mid) {
                pageLength += arr[i];
            } else {
                studentCount++;
                pageLength = 0;
                if (studentCount > k || arr[i] > mid) {
                    return false;
                } else {
                    pageLength += arr[i];
                }
            }
        }
        return true;
    }

    public static int findpages(int[] arr, int k) {
        int n = arr.length;
        int s = 1;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        int e = sum;
        int ans = -1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (isPossible(arr, k, mid)) {
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return ans;

    }

    public static void main(String[] args) {

        int[] arr = { 12, 34, 67, 90 };
        int k = 2;
        System.out.println(findpages(arr, k));
    }
}
