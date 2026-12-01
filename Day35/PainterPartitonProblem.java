package Day35;

//Input arr[] = [5,10,30,20,15] k=3
//output = 35
public class PainterPartitonProblem {
    static boolean isValidAnswer(int[] arr, int k, int mid) {
        int n = arr.length;
        int painterCount = 1;
        int painterLength = 0;
        for (int i = 0; i < n; i++) {
            if (painterLength + arr[i] <= mid) {
                painterLength += arr[i];
            } else {
                painterCount++;
                painterLength = 0;
                if (painterCount > k || arr[i] > mid) {
                    return false;
                } else {
                    painterLength += arr[i];
                }
            }

        }
        return true;
    }

    public static int findPainter(int[] arr, int k) {
        int n = arr.length;
        int s = 0;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        int e = sum;
        int ans = -1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (isValidAnswer(arr, k, mid)) {
                // it means that its a potential answer
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 5, 10, 30, 20, 15 };
        int k = 3;
        System.out.println(findPainter(arr, k));
    }

}
