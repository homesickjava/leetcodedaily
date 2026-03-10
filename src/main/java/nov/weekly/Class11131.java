package nov.weekly;

import java.math.BigDecimal;

public class Class11131 {

    public static void main(String[] args) {
        double[] ans = convertTemperature(122.11);
        System.out.println(ans[0]+", "+ans[1]);
    }

    public static double[] convertTemperature(double celsius) {
        double[] ans = new double[2];
        BigDecimal bigcelsius = new BigDecimal(celsius);
        BigDecimal param1 = new BigDecimal(273.15);
        BigDecimal param2_1 = new BigDecimal(1.8);
        BigDecimal param2_2 = new BigDecimal(32.00);
        ans[0] = bigcelsius.add(param1).setScale(5, BigDecimal.ROUND_HALF_UP).doubleValue();
        ans[1] = bigcelsius.multiply(param2_1).add(param2_2).setScale(5, BigDecimal.ROUND_HALF_UP).doubleValue();
        return ans;
    }


}
