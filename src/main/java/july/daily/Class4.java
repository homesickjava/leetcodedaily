package july.daily;

import java.math.BigDecimal;
import java.util.Arrays;

public class Class4 {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int mid = nums1.length >> 1;
        BigDecimal mid1, mid2;
        if (mid % 2 == 0) {
            mid1 = (new BigDecimal(nums1[mid]).add(new BigDecimal(nums1[mid - 1]))).divide(new BigDecimal(2));
            mid1.setScale(5);
        } else {
            mid1 = new BigDecimal(nums1[mid]).setScale(5);
        }
        mid = nums2.length >> 1;
        if (mid % 2 == 0) {
            mid2 = (new BigDecimal(nums2[mid]).add(new BigDecimal(nums2[mid - 1]))).divide(new BigDecimal(2));
            mid1.setScale(5);
        } else {
            mid2 = new BigDecimal(nums2[mid]).setScale(5);
        }
        if (mid1 == mid2) {
            return mid1.doubleValue();
        } else if (mid1.doubleValue() > mid2.doubleValue()) {

        }
        return 0d;
    }
}
