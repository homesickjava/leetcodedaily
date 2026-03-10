package august.race;

public class Race9443 {

    public static void main(String[] args) {
        int nums[] = new int[]{904163577,321202512,470948612,490925389,550193477,87742556,151890632,655280661,4,263168,32,573703555,886743681,937599702,120293650,725712231,257119393};
        //{744437702,379056602,145555074,392756761,560864007,934981918,113312475,1090,16384,33,217313281,117883195,978927664};
        System.out.println(longestNiceSubarray(nums));
    }

    public static int longestNiceSubarray(int[] nums) {
        int ans = 1;
        for (int L = 0; L < nums.length; L++) {
            int R = L + 1;
            int k = R;
            while (k < nums.length) {
                if ((nums[L] & nums[R]) == 0) {
                    R++;
                    ans = Math.max(ans, R - L + 1);
                } else {
                    ans = 1;
                }
                k++;
            }
        }
        return ans;
    }

    public static int longestNiceSubarray2(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (nums.length == 1) {
            return 1;
        }
        int L = 0;
        int R = 0;
        int max = 1;
        for (int i = 0; i < nums.length - 1; i++) {
            if ((nums[i] & nums[i + 1]) == 0) {
                if (L == 0 && R == 0) {
                    L = i;
                    R = i + 1;
                } else {
                    R++;
                }
            }
        }
        int M = L;
        int N = L;
        for (int i = L; i <= R; i++) {
            for (int j = L + 1; j <= R; j++) {
                if ((nums[i] & nums[j]) == 0) {
                    N = Math.max(N, j);
                } else {
                    break;
                }
            }
        }
        max = Math.max(N - M + 1, max);
        return max;
    }


}
