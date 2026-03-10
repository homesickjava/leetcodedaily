package nov.weekly;



public class Class11061 {

    public static void main(String[] args) {
        int []nums = new int[]{847,847,0,0,0,399,416,416,879,879,206,206,206,272};
        int ans[] = applyOperations(nums);
        for (int k : ans)
            System.out.println(k);
    }

    public static int[] applyOperations(int[] nums) {
        int n = nums.length;
        for (int i = 0; i + 1 < nums.length; i++) {
            if (nums[i] == nums[i + 1]) {
                nums[i] = nums[i] * 2;
                nums[i + 1] = 0;
            }
        }
        int pre = 0;
        int res[] = new int[n];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                res[pre++] = nums[i];
            }
        }
        return res;
    }

    public static int[] applyOperations2(int[] nums) {
        for (int i = 0; i + 1 < nums.length; i++) {
            if (nums[i] == nums[i + 1]) {
                nums[i] = nums[i] * 2;
                nums[i + 1] = 0;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            int L = i, R = L;
            if (L <= R && R < nums.length) {
                if (nums[L] == 0 && nums[R] == 0) {
                    while (R < nums.length && nums[L] == 0 && nums[R] == 0) {
                        R++;
                    }
                }
            }
            if (R > i && R < nums.length) {
                int B = R;
                while (L < R && B < nums.length) {
                    int tmp = nums[L];
                    while ( B < nums.length && nums[B] == 0) {
                        B++;
                    }
                    B = Math.min(B, nums.length - 1);
                    if (L < nums.length) {
                        nums[L] = nums[B];
                        nums[B] = tmp;
                        L++;
                    }
                }
            }
        }
        return nums;
    }

}
