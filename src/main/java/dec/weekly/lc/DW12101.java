package dec.weekly.lc;

public class DW12101 {

    public static void main(String[] args) {
        String[] str = new String[]{"1","01","001","0001"};
        System.out.println(maximumValue(str));
    }

    public static int maximumValue(String[] strs) {
        int max = 0;
        for (String s : strs) {
            char arr[] = s.toCharArray();
            boolean f = false;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) > '9' || s.charAt(i) < '0') {
                    f = true;break;
                }
            }
            if (f) {
                max = Math.max(max, s.length());
            } else {
                max = Math.max(max, Integer.parseInt(s));
            }
        }
        return max;
    }


}
