package dec.daily;


public class Class1775 {

    public static void main(String[] args) {
        int cur = 5;
        int status = 0;
        System.out.println(1 << 5);
        System.out.println((status | (1 << 5)));
    }

    public int minOperations(int[] nums1, int[] nums2) {
        int sum1 = 0, sum2 = 0;
        double avg1 = 0.0d, avg2 = 0.0d;
        int n1 = nums1.length, n2 = nums2.length;
        for (int i = 0; i < n1; i++) {
            sum1 += nums1[i];
        }
        avg1 = sum1 / n1;
        for (int i = 0; i < n2; i++) {
            sum2 += nums2[i];
        }
        avg2 = sum2 / n2;
//        Arrays.sort();
        return 0;
    }


}
