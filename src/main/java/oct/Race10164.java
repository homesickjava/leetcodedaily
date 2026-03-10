package oct;


import java.util.Deque;
import java.util.LinkedList;

public class Race10164 {

    public static void main(String[] args) {
        int num[] = new int[]{1,1,1,1};
        System.out.println(countSubarrays(num, 1,1));
    }

    public static long countSubarrays(int[] nums, int minK, int maxK) {
        long min = -1, max = -1, index = -1, count = 0;
        for (int i = 0; i < nums.length; i++) {
            /**
             *  i = 0, nums[i] = 1  : Math.min((min = 1 == 1, 0), (max = 1 == 5, -1)    min = 0, max = -1, index = -1
             *                        -1
             *                        - (index = 1 < 1 || 1 > 5 , -1)
             *                        -2
             *  i = 1, nums[i] = 3  : Math.min((min = 3 == 1, 0), (max = 3 == 5, -1)    min = 0, max = -1, index = -1
             *                        -1
             *                        - (index = 3 < 1 || 3 > 5 , -1)
             *                        -2
             *  i = 2, nums[i] = 5  : Math.min((min = 5 == 1, 0), (max = 5 == 5, 2)    min = 0, max = 2, index = -1
             *                        0
             *                        - (index = 5 < 1 || 5 > 5 , -1)
             *                        1
             *  i = 3, nums[i] = 2  : Math.min((min = 2 == 1, 0), (max = 2 == 5, 2)    min = 0, max = 2, index = -1
             *                        0
             *                        - (index = 2 < 1 || 2 > 5 , -1)
             *                        1
             *  i = 4, nums[i] = 7  : Math.min((min = 7 == 1, 0), (max = 7 == 5, 2)    min = 0, max = 2, index = 4
             *                        0
             *                        - (index = 7 < 1 || 7 > 5 , 4)
             *                        -4
             *  i = 5, nums[i] = 5  : Math.min((min = 5 == 1, 0), (max = 5 == 5, 5)    min = 0, max = 5, index = 4
             *                        0
             *                        - (index = 5 < 1 || 5 > 5 , 4)
             *                        -4
             *
             */
            /**
             *  i = 0, nums[i] = 1  : Math.min((min = 1 == 1, 0), (max = 1 == 1, 0)    min = 0, max = 0, index = 1
             *                        0
             *                        - (index = 1 < 1 || 1 > 1 , -1)
             *                        1
             *  i = 1, nums[i] = 1  : Math.min((min = 1 == 1, 1), (max = 1 == 1, 1)    min = 1, max = 1, index = 2
             *                        1
             *                        - (index = 1 < 1 || 1 > 1 , -1)
             *                        2
             *  i = 2, nums[i] = 1  : Math.min((min = 1 == 1, 2), (max = 1 == 1, 2)    min = 2, max = 2, index = 3
             *                        2
             *                        - (index = 1 < 1 || 1 > 1 , -1)
             *                        3
             *  i = 3, nums[i] = 1  : Math.min((min = 1 == 1, 3), (max = 1 == 1, 3)    min = 3, max = 3, index = 4
             *                        3
             *                        - (index = 1 < 1 || 1 > 1 , -1)
             *                        4
             *
             */
            count += Math.max(0,
                              Math.min(min = nums[i] == minK ? i : min,
                                       max = nums[i] == maxK ? i : max)
                              - (index = nums[i] < minK || nums[i] > maxK ? i : index));
        }
        return count;
    }

    public static long countSubarrays2(int[] nums, int minK, int maxK) {
        int ans = 0;
        if(nums.length == 0 || nums == null) return 0l;
        Deque<Integer> deque = new LinkedList<>();
        for(int j = 0, i = 0; j < nums.length && i <= j; i++, j++) {
            // 删除 deque 中对应的 nums[i-1]
            if(i > 0 && deque.peekFirst() > maxK)
                deque.removeFirst();
            // 保持 deque 递减
            while(!deque.isEmpty() && deque.peekLast() < minK)
                deque.removeLast();
            deque.addLast(nums[j]);
            // 记录窗口最大值
            if(i >= 0) {
                int max = deque.peekFirst();
                int min = deque.peekLast();
                int k = j;
                while (k >= 0) {
                    if (max == maxK && min == minK) {
                        ans++;
                    }
                    k--;
                }
            }
        }
        return ans;
    }


}
