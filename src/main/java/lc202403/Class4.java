package lc202403;

public class Class4 {

    public static void main(String[] args) {
        int nums1[] = {1,2}, nums2[] = {3,4};
        System.out.println(findMedianSortedArrays(nums1, nums2));
    }

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int N = nums1.length, M = nums2.length;
        int []arr = new int[N + M];
        int idx = 0, min = N < M ? N : M, max = N == min ? M : N;
        int i1 = 0, i2 = 0;
        for (int i = 0; i < M + N; i++) {
            if (i1 < N && i2 < M) {
                if (nums1[i1] < nums2[i2]) {
                    arr[idx++] = nums1[i1++];
                } else {
                    arr[idx++] = nums2[i2++];
                }
            }
        }
        if (i1 == N) {
            for (int i = i2; i < M; i++) {
                arr[idx++] = nums2[i];
            }
        } else if (i2 == M) {
            for (int i = i1; i < N; i++) {
                arr[idx++] = nums1[i];
            }
        }
        if ((M + N) % 2 == 0 ) {
            int mid = (N + M - 1) /2;
            return (double)(arr[mid] + arr[mid + 1]) / 2;
        } else {
            return arr[(N + M - 1) / 2];
        }
    }

}
