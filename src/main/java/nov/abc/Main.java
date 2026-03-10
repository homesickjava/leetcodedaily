package nov.abc;

import java.io.BufferedInputStream;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(new BufferedInputStream(System.in));
        String s = sc.next();
        int N = Integer.parseInt(s);
        int nums[] = new int[N];
        for (int i = 0; i < N; i++) {
            nums[i] = Integer.parseInt(sc.next());
        }
        int n = nums.length;
        Arrays.sort(nums);
        if (nums[0] == nums[n - 1]) {
            System.out.println("0");
        }
        int times = 0;
        int max3 = 0, min3 = 0, max2 = 0, min2 = 0, max6 = 0, min6 = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] != 1 && (nums[i] % 2 != 0 && nums[i] % 3 != 0)) {
                System.out.println("-1");
            } else {
                if (nums[i] % 3 == 0) {
                    max3 = Math.max(max3, nums[i]);
                    min3 = Math.min(min3, nums[i]);
                }
                if (nums[i] % 2 == 0 && nums[i] % 6 != 0 ) {
                    max2 = Math.max(max2, nums[i]);
                    min2 = Math.min(min2, nums[i]);
                }
            }
        }
        if (min3 == nums[0]) {
            times += (max3 - min3) / 3;
        } else {
            times += max3 / 3;
        }
        if (min2 == nums[0]) {
            times += (max2 - min2) / 2;
        } else {
            times += max2 / 2;
        }
        System.out.println(times);
    }

}
