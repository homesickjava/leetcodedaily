package nov.weekly;

public class W11271 {

    public static void main(String[] args) {
        System.out.println(pivotInteger(8));
    }

    public static int pivotInteger(int n) {
        int sum1 = 0, sum2 = 0;
        int k = n / 2;
        for (int i = 1; i <= n; i++) {
            if (i < k)
                sum1 += i;
            else
                sum2 += i;
        }
        sum1 += k;
        while (sum1 < sum2) {
            sum1 += k + 1;
            sum2 -= k;
            k = k + 1;
            if (sum1 == sum2) {
                return k;
            }
        }
        return -1;
    }

}
