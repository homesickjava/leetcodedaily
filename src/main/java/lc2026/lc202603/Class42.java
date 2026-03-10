package lc2026.lc202603;


import java.util.WeakHashMap;

public class Class42 {

    public static void main(String[] args) {
        int height[] = new int[]{0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(height));
    }

    public static int trap(int[] height) {
        int N =  height.length;
        int l = 0, r = N - 1;
        int leftMax = 0, rightMax = 0;
        int ans = 0;
        while (l < r) {
            leftMax = Math.max(leftMax, height[l]);
            rightMax = Math.max(rightMax, height[r]);
            if (leftMax < rightMax) {
                ans += leftMax - height[l];
                l++;
            } else {
                ans += rightMax - height[r];
                r--;
            }
        }
        return ans;
    }

    public static int trap2(int[] height) {
        int N =  height.length;
        int l = 0, r = N - 1;
        boolean visit[] = new boolean[N];
        while (l + 1 < N && height[l + 1] > height[l]) l++;
        while (r - 1 >= 0 && height[r - 1] > height[r]) r--;
        int ans = 0;
        int L = l, R = L + 1;
        while (R < N) {
            if (height[R] >= height[L]) {
                int t = R - 1;
                while (t > L) {
                    visit[t] = true;
                    ans += height[L] - height[t];
                    t--;
                }
                L = R;
                R = L + 1;
            } else {
                R++;
            }
        }
        R = r; L = R - 1;
        while (L >= 0) {
            if (height[L] >= height[R]) {
                int t = L + 1;
                while (t < R && !visit[t]) {
                    visit[t] = true;
                    ans += height[R] - height[t];
                    t++;
                }
                R = L;
                L = R - 1;
            } else {
                L--;
            }
        }
        return ans;
    }

}
