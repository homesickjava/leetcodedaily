package lc202404.window;

public class Class1423 {

    public static void main(String[] args) {
        int[] cp = new int[]{1,79,80,1,1,1,200,1};
        System.out.println(maxScore(cp, 3));
    }

    public static int maxScore(int[] cardPoints, int k) {
        int N = k * 2;
        int arr[] = new int[N];
        int idx = 0;
        for (int i = cardPoints.length - k; i < cardPoints.length; i++) {
            arr[idx++] = cardPoints[i];
        }
        for (int i = 0; i < k; i++) {
            arr[idx++] = cardPoints[i];
        }
        int l = 0, r = l, sum = 0, ans = 0;
        while (l <= r && r < N) {
            while (r < l + k && r < N) {
                sum += arr[r];
                r++;
            }
            ans = Math.max(ans, sum);
            sum -= arr[l];
            l++;
        }
        return ans;
    }


}
