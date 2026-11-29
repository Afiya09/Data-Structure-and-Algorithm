//69. Sqrt(x)
// Given a non-negative integer x, return the square root of x rounded down to the nearest integer. The returned integer should be non-negative as well.You must not use any built-in exponent function or operator.
// For example, do not use pow(x, 0.5) in c++ or x ** 0.5 in python.
// Example 1:Input: x = 4 Output: 2
// Example 2: Input: x = 8 Output: 2
package Day34;

public class Leetcode69 {
    public static int mySqt(int x) {
        int s = 1;
        int e = x;
        int ans = -1;
        // if x is equal to 0
        if (x == 0) {
            return 0;
        }

        // binaty logic
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (mid == x / mid) {
                return mid;
            } else if (mid > x / mid) {
                // move left
                e = mid - 1;
            } else {
                // store potential ans
                ans = mid;
                // move right
                s = mid + 1;
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        // int x = 4;
        int x = 8;
        int output = mySqt(x);
        System.out.println(output);

    }

}
