package oct;

public class Race10163 {

    public static void main(String[] args) {
        System.out.println(sumOfNumberAndReverse(0));
    }

    public static boolean sumOfNumberAndReverse(int num) {
        int bia = num / 2;
        boolean f = false;
        for (int i = num; i >= bia; i--) {
            int rev = Integer.parseInt(new StringBuilder().append(i).reverse().toString());
            if (i + rev == num) {
                return true;
            }
        }
        return f;
    }

}
