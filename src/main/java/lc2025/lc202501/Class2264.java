package lc2025.lc202501;

public class Class2264 {

    public static void main(String[] args) {
        String num = "2300019";
        System.out.println(largestGoodInteger(num));
    }

    public static String largestGoodInteger(String num) {
        char[] chars = num.toCharArray();
        int cnt = 1;
        StringBuilder sb = new StringBuilder();
        char c = '#';
        for (int i = 1; i < chars.length; i++) {
            if (chars[i - 1] == chars[i]) cnt++;
            else {
                cnt = 1;
            }
            if (cnt >= 3) {
                c = chars[i] > c ? chars[i] : c;
            }
        }
        if (c >= '0') sb.append(c).append(c).append(c);
        return sb.toString();
    }
}
