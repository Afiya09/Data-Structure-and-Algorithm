package Day36;

import java.util.Arrays;

//minimum distance between any two cows is as large as possible
//input : stalls = [1,2,8,4,9] k=3
//output:3
public class AggresiveCow {

    static boolean isValidAns(int[] stalls, int k, int mid) {
        int n = stalls.length;
        // initial cow count
        int cowCount = 1;
        // first cow is placed at index 0
        int lastPosition = 0;

        for (int i = 1; i < n; i++) {
            // check if the diffence between two cows is greater or equal to mid
            if (stalls[i] - stalls[lastPosition] >= mid) {
                cowCount++;
                // position update
                lastPosition = i;
                // check cowCount
                if (cowCount == k) {
                    return true;
                }
            }
        }
        return false;

    }

    public static int aggressiveCows(int[] stalls, int k) {
        int n = stalls.length;
        Arrays.sort(stalls);
        int s = 0;
        int e = stalls[n - 1] - stalls[0];
        int ans = -1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (isValidAns(stalls, k, mid)) {
                ans = mid;
                // move right
                s = mid + 1;
            } else {
                // move left
                e = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] stalls = { 1, 2, 8, 4, 9 };
        int k = 3;
        System.out.println(aggressiveCows(stalls, k));
    }

}
