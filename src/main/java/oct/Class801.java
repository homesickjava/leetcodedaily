package oct;

import java.util.Arrays;

public class Class801 {

    public static void main(String[] args) {
        int num1[] = new int[]{0,7,8,10,10,11,12,13,19,18};
        int num2[] = new int[]{4,4,5,7,11,14,15,16,17,20};
        System.out.println(minSwap(num1, num2));
    }

    public static int minSwap(int[] nums1, int[] nums2) {
        return -1;
    }

    public void process(int[] nums1, int[] nums2, int i, int count) {
        if (i == nums1.length) {

        }
    }

    /**
     * [0,2,5,8,9,10,12,14,18,19,20,20,24,27,28,31,33,34,36,38]
     * [1,2,5,7,8,9, 11,17,15,16,19,21,28,29,30,31,33,34,38,39]
     */
    public static int minSwap2(int[] nums1, int[] nums2) {
        int N = nums1.length;
        int count1 = 0;
        int count2 = 0;
        int max = 0;
        for (int i = 1; i < N; i++) {
            if (nums1[i - 1] >= nums1[i] || nums2[i - 1] >= nums2[i]) {
                int[] ints1 = Arrays.copyOf(nums1, N);
                int[] ints2 = Arrays.copyOf(nums2, N);
                int j = i;
                while (j >= 1 && (ints1[j - 1] >= ints1[j] || ints2[j - 1] >= ints2[j])) {
                    int tmp = ints1[j - 1];
                    ints1[j - 1] = ints2[j - 1];
                    ints2[j - 1] = tmp;
                    count1++;
                    j--;
                }
                ints1 = Arrays.copyOf(nums1, N);
                ints2 = Arrays.copyOf(nums2, N);
                int k = i;
                while (k < N && (ints1[k-1] >= ints1[k] || ints2[k - 1] >= ints2[k] )) {
                    int tmp = ints1[k];
                    ints1[k] = ints2[k];
                    ints2[k] = tmp;
                    count2++;
                    if (count2 > count1) {
                        break;
                    }
                    k++;
                }
                if (count1 <= count2) {
                    j = i;
                    while (j >= 1 && (nums1[j - 1] >= nums1[j] || nums2[j - 1] >= nums2[j])) {
                        int tmp = nums1[j - 1];
                        nums1[j - 1] = nums2[j - 1];
                        nums2[j - 1] = tmp;
                        j--;
                    }
                } else {
                    k = i;
                    while (k < N) {
                        nums1[k] = ints1[k];
                        nums2[k] = ints2[k];
                        k++;
                    }
                }
                max += Math.min(count1, count2);
                count2 = 0;
                count1 = 0;
            }
        }
        return max;
    }
}
