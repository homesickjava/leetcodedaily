package oct;

public class Race10303 {

    public static void main(String[] args) {
        System.out.println(makeIntegerBeautiful(467, 6));
    }

    public static long makeIntegerBeautiful(long n, int target) {
        String s = String.valueOf(n);
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            sum += Integer.parseInt(String.valueOf(s.charAt(i)));
        }
        if (sum <= target) {
            return 0;
        }
        int weishu = s.length();
        boolean f = false;
        if (weishu > String.valueOf(target).length()) {
            int num0 = Integer.parseInt(String.valueOf(s.charAt(0)));
            long ans = (long) ((num0 + 1) * Math.pow(10, weishu - 1) - n);
            if ((num0 + 1) < target) {
                return ans;
            } else {
                f = true;
            }
        }
        if (weishu <= String.valueOf(target).length() || f)
            return (long) (1 * Math.pow(10, weishu) - n);
        return 0;
    }

}
