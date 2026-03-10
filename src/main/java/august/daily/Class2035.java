package august.daily;

import java.util.Arrays;

public class Class2035 {

    public static void main(String[] args) {
        System.out.println(Integer.bitCount(7));
        int nums[] = new int[]{3,9,7,3};
        System.out.println(minimumDifference(nums));
    }


    public static int minimumDifference(int[] nums) {
        Arrays.sort(nums);
        int sum = Arrays.stream(nums).sum();
        int cnt = Integer.bitCount(sum);
        int avg = sum / 2;
        int size = nums.length / 2;
        int sum1 = 0;
        int L = 0;
        int R = nums.length - 1;
        int mid = (L + R) >> 1;
        L = mid;
        R = mid;
        sum1 += nums[mid];
        int count = 1;
        while (count < size) {
            if (sum1 > avg && L > 0) {
                sum1 += nums[--L];
            } else {
                if (R < nums.length - 1) {
                    sum1 += nums[++R];
                }
            }
            ++count;
        }
        return Math.abs(sum - sum1 - sum1);
    }

    public static int minimumDifference2(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        if (n == 2) {
            return Math.abs(nums[0] - nums[1]);
        }
        if (n == 4) {
            return Math.abs(nums[0] + nums[3] - nums[1] - nums[2]);
        }
        int size = n / 2;
        int mid = (0 + (n-1)) >> 1;
        int sum1 = nums[mid];
        int sum2 = nums[mid + 1];
        int L = mid;
        int R = mid+1;
        int r = 1;
        int count = 1;
        while (L >= 0 && count < size && R < n) {
            if (sum1 < sum2) {
                if (nums[L - r] + nums[R + r] > nums[L - r - r] + nums[R + r + r]) {
                    sum1 += nums[L - r] + nums[R + r];
                    sum2 += nums[L - r - r] + nums[R + r + r];
                } else {
                    sum2 += nums[L - r] + nums[R + r];
                    sum1 += nums[L - r - r] + nums[R + r + r];
                }
                L = L - r - r;
                R = R + r + r;
            }
            count += 2;
        }
        return Math.abs(sum2 - sum1);
    }

}
