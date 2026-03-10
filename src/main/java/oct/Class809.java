package oct;

import java.util.Arrays;

public class Class809 {

    public static void main(String[] args) {
        String []words = new String[]{"dinnssoo","ddinso","ddiinnso","ddiinnssoo","ddiinso","dinsoo","ddiinsso","dinssoo","dinso"};
        System.out.println(check("aaa", "aaaa"));
//        System.out.println(expressiveWords("dddiiiinnssssssoooo", words));
    }

    /**
     * heeellooo
     * hello
     * hi
     * hello
     * heeelllllooo
     */
    public static int expressiveWords(String s, String[] words) {
        int ans = 0;
        for (String w : words)
            if (check(s, w))
                ans++;
        return ans;
    }


    /**
     * 采用双指针法
     * s 的指针 ： i, i2
     * w 的指针 ： j, j2
     * s[i]与s[i2]判断字符是否相同，如果相同i2++，
     * w[j]与s[j2]判断字符是否相同，如果相同j2++
     *          判断 i2 - i的值，如果
     *              i2 - i != j2 - j  (dddiiiinnssssssoooo 与 ddinnnnso 中的n字符)
     *              且 i2 - i < Math.max(3, j2 - j)  即 i2 - i = 2 ，j2 - j = 1， i2 - i < 3，不符合“长度达到3”的要求
     *              换言之， i2 - i >= 3，或者 i2 - i >= j2 - j
     */
    public static boolean check(String s, String w) {
        int n = s.length(), m = w.length(), i = 0, j = 0;
        for (int i2 = 0, j2 = 0; i2 < n && j2 < m; i = i2, j = j2) {
            if (s.charAt(i) != w.charAt(j)) return false;
            while (i2 < n && s.charAt(i2) == s.charAt(i)) i2++;
            while (j2 < m && w.charAt(j2) == w.charAt(j)) j2++;
            if (i2 - i != j2 - j && i2 - i < Math.max(3, j2 -j)) return false;
        }
        return i == n && j == m;
    }

}
