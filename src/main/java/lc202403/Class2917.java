package lc202403;

public class Class2917 {

    public static void main(String[] args) {
        int nums[] = new int[]{7,12,9,8,9,15}, k = 4;
        System.out.println(findKOr(nums, k));
    }

    public static int findKOr(int[] nums, int k) {
        int ans = 0;
        for (int i = 0; i < 31; i++) {
            int cnt = 0;
            for (int j = 0; j < nums.length; j++) {
                if (((nums[j] >> i) & 1) == 1) {
                    cnt++;
                }
            }
            if (cnt >= k) {
                ans |= 1 << i;
            }
        }
        return ans;
    }

}
