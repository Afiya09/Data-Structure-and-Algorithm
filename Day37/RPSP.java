package Day37;

//ROTI PRATA SPOJ Problem
//Example Input: n=10 n is total number of prata, l=4  l is the number of cooks, ranks=[1,2,3,4]
//rank r take r minutes to cook 1 prata, 2*r minutes to cook 2 prata, 3*r minutes to cook 3 prata and so on
//Output: 12
//Find the minimum amount of time required for all pratas to be cooked. 
public class RPSP {
    static boolean isValidAns(int p, int[] cook, int mid) {
        int m = cook.length;
        int parataCount = 0;

        for (int i = 0; i < m; i++) {
            int currentCookRank = cook[i];
            int timeTaken = 0;
            int j = 1;
            while (timeTaken <= mid) {
                if (timeTaken + j * currentCookRank <= mid) {
                    timeTaken += j * currentCookRank;
                    parataCount++;
                    j++;
                } else {
                    break;
                }
            }
            if (parataCount >= p) {
                return true;
            }
        }
        return false;
    }

    public static int minTimeToCookParatas(int p, int[] cook, int n) {
        // p no. of paratas
        // n no. of cooks
        int m = cook.length;
        int maxRank = -1;
        for (int i = 0; i < m; i++) {
            if (cook[i] > maxRank) {
                maxRank = cook[i];
            }
        }
        int s = 0;
        int e = maxRank * (p * (p + 1) / 2);
        int ans = -1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (isValidAns(p, cook, mid)) {
                // store ans
                ans = mid;
                // move left
                e = mid - 1;
            } else {
                // move right
                s = mid + 1;
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        int p = 10;
        int[] cook = { 1, 2, 3, 4 };
        int n = 4;

        System.out.println(minTimeToCookParatas(p, cook, n));

    }
}