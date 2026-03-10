package oct;


public class Class11 {

    public static void main(String[] args) {
        int height[] = new int[]{1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }

    public static int maxArea(int[] height) {
        int n = height.length;
        int L = 0, R = n - 1;
        int len = R - L;
        int minH = Math.min(height[R], height[L]);
        int max = minH * len;
        while (L <= R) {
            len = R - L;
            if (height[L + 1] > minH && height[R - 1] > minH) {
                if (height[L + 1] < height[R - 1]) {
                    L++;
                } else {
                    R--;
                }
            }
            minH = Math.min(height[R], height[L]);
            max = Math.max(max, minH * len);
        }
        return max;
    }
}
