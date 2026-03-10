package jisuanzhihun;

public class Class330 {

    public static void main(String[] args) {
        int[] num = new int[]{1,2,31,33};
        int n = 2147483647;
        System.out.println(minPatches(num, n));
    }

    public static int minPatches(int[] nums, int n) {
        int res = 0, s = 1, i = 0;
        while (s <= n) {
            if (i < nums.length && nums[i] <= s) {
                s += nums[i];
                i++;
            } else {
                s *= 2;
                res++;
            }
        }
        return res;
    }

}
