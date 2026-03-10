package lc2025.lc202503;

import java.util.*;

public class Class15 {

    public static void main(String[] args) {
        int[] nums = new int[]{-3,-3,0,-5};
        List<List<Integer>> res = threeSum(nums);
        for (int i = 0; i < res.size(); i++) {
            for (int k : res.get(i)) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }


    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int N = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < N - 1; i++) {
            while (i > 0 && i < N - 1 && nums[i] == nums[i - 1]) i++;
            if (i >= N) return res;
            if (nums[i] > 0) return res;
            if (nums[N - 1] < 0) return res;
            int left = i + 1, right = N - 1;
            while (left < N && right > 0 && left < right) {
                int Sum = nums[i] + nums[left] + nums[right];
                while (left < right && Sum < 0) {
                    left++;
                    if (left < N)
                        Sum = nums[i] + nums[left] + nums[right];
                    else break;
                }
                while (left < right && Sum > 0) {
                    right--;
                    if (right > 0)
                        Sum = nums[i] + nums[left] + nums[right];
                    else break;
                }
                while (left < right && Sum == 0) {
                    List<Integer> item = new ArrayList<>();
                    item.add(nums[i]); item.add(nums[left]); item.add(nums[right]);
                    res.add(item);
                    left++;right--;
                    while (left < right && nums[left] == nums[left - 1]) left++;
                    while (right > left && right < N - 1 && nums[right] == nums[right + 1]) right--;
                    if (left < right)
                        Sum = nums[i] + nums[left] + nums[right];
                    else
                        break;
                }
            }
        }
        return res;
    }
}
