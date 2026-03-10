package dec.zuoshen.c202211MonW5;


public class C202211MonW5_2 {

    public static void main(String[] args) {
        System.out.println(convert("ABCD", 3));
    }

    /**
     * 力扣题：6
     * https://leetcode.cn/problems/zigzag-conversion/
     */
    public static String convert(String s, int numRows) {
        int n = s.length();
        if (numRows == 1 || numRows >= n) {
            return s;
        }
        char ans[] = new char[n];
        int time = 2 * numRows - 2;
        int fill = 0;
        for (int i = 0; i < numRows; i++) {
            for (int j = i, nextColTop = time; j < n ; j += time, nextColTop += time) {
                ans[fill++] = s.charAt(j);
                if (i > 0 && i < numRows - 1 && nextColTop - i < n) {
                    ans[fill++] = s.charAt(nextColTop - i);
                }
            }
        }
        return String.valueOf(ans);
    }

}
