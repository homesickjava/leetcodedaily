package dec.weekly.lc;

public class DW12243 {

    public static void main(String[] args) {
        System.out.println(minimizeSet(2, 7, 1, 3));
    }

    public static int minimizeSet(int divisor1, int divisor2, int uniqueCnt1, int uniqueCnt2) {
        int res = 0;
        int max = 1000000000;
        int count1 = 0;
        int count2 = 0;
        for (int i = 1; i <= max && count1 <= uniqueCnt1 && count2 <= uniqueCnt2; i++) {
            if (i % divisor1 != 0) {
                count1++;
            }
            if (i % divisor2 != 0) {
                count2++;
            }
            res = i;
        }
        return res;
    }

}
