package j202308.hwod;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class DW0916 {

    public static void main(String[] args) {
        int nums[] = new int[]{72,13,21,35,52};
        List<Integer> num = new ArrayList<>();
        num.add(3);num.add(4);num.add(5);num.add(1);num.add(2);
        System.out.println(minimumRightShifts(num));
    }


    public static int minLengthAfterRemovals(List<Integer> nums) {
        int n = nums.size();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = nums.get(i);
        }
        Integer id[] = new Integer[n];
        for (int i = 0; i < n; i++) {
            id[i] = i;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> arr[id[a]] - arr[id[b]]);
        for (int i = 0; i < n; i++) {
            pq.add(nums.get(i));
        }
        return 0;
    }

    public static int minimumRightShifts(List<Integer> nums) {
        int n = nums.size();
        int []arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = nums.get(i);
        }
        int count = 0, pos = 0, max = -1;
        boolean f = false;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                count++;
                pos = i;
                if (max == -1) max = arr[i];
            } else {
                if (max != -1 && (max < arr[i] || max < arr[i + 1])) {
                    f = true;
                }
            }
        }
        if (count == 0) return 0;
        else if (count == 1) {
            if (f) return -1;
            return  n - (pos + 1);
        }
        else return -1;
    }




    public static int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            int k = i - 2;
            while (k >= 0) {
                dp[i] = nums[i] + dp[k];
            }
        }
        return 0;
    }
}
