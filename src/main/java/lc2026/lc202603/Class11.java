package lc2026.lc202603;


import java.util.PriorityQueue;

public class Class11 {

    public static void main(String[] args) {
        int[] height = new int[]{1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }

    public static int maxArea(int[] height) {
        int N = height.length;
        if(N == 2) return Math.min(height[0], height[1]);
        int max = 0;
        int l = 0, r = N - 1;
        while (l < r) {
            int low = Math.min(height[l], height[r]);
            max = Math.max(max, low * (r - l));
            if (low == height[l]) {
                l++;
            } else {
                r--;
            }
        }
        return max;
    }
}
