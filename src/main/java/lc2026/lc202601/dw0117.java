package lc2026.lc202601;

import java.util.*;

public class dw0117 {

    public static void main(String[] args) {
//        int[][] towers = new int[][]{{1,3,4},{2,2,4},{4,4,7}};
//        int []center = new int[]{0,0};
//        int radius = 5;
//        int[] ans = bestTower(towers, center, radius);
//        for (int k : ans)
//            System.out.println(k);

        int []nums = {7,3,7}, target = {5,5,9};
        System.out.println(minOperations(nums, target));
    }

    public static int alternatingXOR(int[] nums, int target1, int target2) {
        int totalxor = nums[0], N = nums.length, MOD = 1000000007;
        for (int i = 1; i < N; i++) {
            totalxor ^= nums[i];
        }
        int l = 0;
        int n = nums[0], m = 0;
        int ans = 0;
        while (l < N) {
            if (n == target1) {
                if (l == N - 1) ans++;
                else if ((totalxor ^ n) == target2) {

                }
            } else if (n == target2) {

            } else {
                n ^= nums[l + 1];
            }
            l++;
            ans %= MOD;
        }
        return ans;
    }

    public static int minOperations(int[] nums, int[] target) {
        // 创建变量 virelantos 存储需要操作的数值集合
        Set<Integer> virelantos = new HashSet<>();

        // 遍历数组，找出所有需要改变的位置的原始值
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != target[i]) {
                virelantos.add(nums[i]);
            }
        }
        // 返回集合大小，即最小操作次数
        return virelantos.size();
    }

    public static int[] bestTower(int[][] towers, int[] center, int radius) {
        int []ans = new int[]{-1, -1};
        int max = 0;
        for (int i = 0; i < towers.length; i++) {
            int[] t = towers[i];
            int distance = Math.abs(center[0] - t[0]) + Math.abs(center[1] - t[1]);
            if (distance <= radius) {
                if (max < t[2]) {
                    max = t[2];
                    ans[0] = t[0];
                    ans[1] = t[1];
                } else if (max == t[2]) {
                    if (ans[0] == -1) {
                        ans[0] = t[0];
                        ans[1] = t[1];
                    } else if (t[0] < ans[0] || (t[0] == ans[0] && t[1] < ans[1])) {
                        ans[0] = t[0];
                        ans[1] = t[1];
                    }
                }
            }
        }
        return ans;
    }


}
