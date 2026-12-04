package Day36;

//max of min
//Input: tress=[20,15,10,11] m=7
//output : 15
public class EKOSPOJ {
    static boolean isValidAns(int[] trees, int m, int mid) {
        int n = trees.length;
        // total wood count
        int totalWoodCount = 0;
        for (int i = 0; i < n; i++) {
            if (trees[i] > mid) {
                int currentTreeWood = trees[i] - mid;
                totalWoodCount += currentTreeWood;
            }
        }
        if (totalWoodCount >= m) {
            return true;
        } else {
            return false;
        }
    }

    public static int maxSawHeight(int[] trees, int m) {
        int n = trees.length;
        int s = 0;
        int max = -1;
        for (int i = 0; i < n; i++) {
            if (trees[i] > max) {
                max = trees[i];
            }
        }
        int e = max;
        int ans = -1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (isValidAns(trees, m, mid)) {
                ans = mid;
                // move right
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] trees = { 20, 15, 10, 17 };
        int m = 7;
        System.out.println(maxSawHeight(trees, m));

    }

}
