package oct;

public class Class795 {

    public static void main(String[] args) {
        int nums[] = new int[]{2,9,2,5,6};
        System.out.println(numSubarrayBoundedMax(nums, 2, 8));
    }

    public static int numSubarrayBoundedMax(int[] nums, int left, int right) {
        int ans = 0;
        int n = nums.length;
        if (left == right) {
            for (int i = 0; i < n; i++) {
                if (nums[i] == left) {
                    ans++;
                }
            }
            return ans;
        }
        for (int i = 0; i < n; i++) {
            int L = i;
            if (nums[L] > right || nums[L] < left) {
                while (nums[L] > right || nums[L] < left) {
                    L++;
                }
            }
            if (L < n) {
                int R = L;
                if (R < n - 1)
                    ans += 1;
                if (nums[R] <= right && nums[R] >= left) {
                    while (R < n && nums[R] <= right && nums[R] >= left) {
                        R++;
                        ans++;
                    }
                }
                i = R + 1;
            } else {
                break;
            }
        }
        return ans;
    }


}
