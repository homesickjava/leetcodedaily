package lc2025;

import java.util.HashMap;
import java.util.Map;

public class Class2179 {

    public static void main(String[] args) {
        int []nums1 = new int[]{13,14,10,2,12,3,9,11,15,8,4,7,0,6,5,1};
        int nums2[] = new int[]{8,7,9,5,6,14,15,10,2,11,4,13,3,12,1,0};
        System.out.println(goodTriplets(nums1, nums2));
    }

    public static long goodTriplets(int[] nums1, int[] nums2) {
        int N = nums1.length;
        Map<Integer, Integer> map = new HashMap<>();
        Map<Integer, Integer> map2 = new HashMap<>();
        for (int i = 0; i < N; i++) {
            map.put(nums1[i], i);
            map2.put(nums2[i], i);
        }
        long ans = 0l;
        for (int i = 1; i < N; i++) {
            int x = nums1[i];
            int i2 = map2.get(x);
            int p = 0, q = 0;
            for (int j = 0; j < i; j++) {
                int y = nums1[j];
                if (map2.get(y) < i2) p++;
            }
            for (int j = i + 1; j < N; j++) {
                int z = nums1[j];
                if (map2.get(z) > i2) q++;
            }
            ans += p * q;
        }
        return ans;
    }

    public static long goodTriplets2(int[] nums1, int[] nums2) {
        long ans = 0l;
        int N = nums1.length;
        int x1, y1, z1, x2, y2, z2;
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                for (int k = j + 1; k < N; k++) {
                    x1 = nums1[i]; y1 = nums1[j]; z1 = nums1[k];
                    for (int l = 0; l < N; l++) {
                        if (nums2[l] == x1) {
                            for (int m = l + 1; m < N; m++) {
                                if (nums2[m] == y1) {
                                    for (int n = m + 1; n < N; n++) {
                                        if (nums2[n] == z1) {
                                            ans += 1l;
                                            System.out.println(x1 + " " + y1 + " " + z1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return ans;
    }

}
