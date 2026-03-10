package lc202408.ximenzi;

public class Count369 {

    public int solution(int num) {
        // ÔÚÕâ?Ğ´´úÂë
        int res = 0;
        for (int i = 0; i <= num; i++) {
            char[] tmp = String.valueOf(i).toCharArray();
            for (int j = 0; j < tmp.length; j++) {
                if (tmp[j] == '3' || tmp[j] == '6' || tmp[j] == '9') {
                    res++;
                }
            }
        }
        return res;
    }
}
