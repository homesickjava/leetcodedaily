package lc2026.lc202603;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public class Class1545 {

    public static void main(String[] args) {
        System.out.println(findKthBit(4, 11));
    }

    /** 100000 - 1 = 11111
     * S1 = "0"   (1 << k - 1   10 - 1 = 1, 其中t = (n-1)*2 + 1， len = 1, pos = 0
     * S2 = "011"  (1 << k - 1   1000 - 1 = 111   ， 其中，t = (n-1)*2 + 1, len = (len*2+1), pos = 0
     * S3 = "0111001" (1 << k - 1   10000000 - 1 = 1111111  其中，t = t * 2 + 1, len = (len*2+1), pos = 0
     * S4 = "011100110110001" (1 << k - 1   1000000000000000 - 1 = 111111111111111 其中，t = t * 2 + 1, pos= 2
     * S4 = "0111001101100011011100100110001"  其中，t = t * 2 + 1, pos= 8
     *
     */
    public static char findKthBit(int n, int k) {
        return findKthChar(n, k);
    }

    static Map<Integer, String> map = new HashMap<>();
    static Map<Integer, String> revmap = new HashMap<>();
    public static char findKthChar(int n, int k) {
        if (n == 1) return '0';
        int mid = 1 << (n - 1);
        if (k == mid) return '1';
        else if (k < mid) {
            return findKthChar(n - 1, k);
        } else {
            char ch = findKthChar(n - 1, mid - (k - mid));
            return ch == '0' ? '1' : '0';
        }
    }

    public static void mapNStr(int n) {
        int p = 0;
        String s = "1";
        String MIDSTR = "1";
        map.put(p, s);
        StringBuffer fullStr = new StringBuffer(s);
        StringBuffer halfEnd = new StringBuffer();
        for (p = 1; p <= n; p++) {
            halfEnd.append(getXor(getT(p), p - 1));
            halfEnd.reverse();
            fullStr.append(MIDSTR).append(halfEnd);
            map.put(p, new String(fullStr));
            revmap.put(p, halfEnd.toString());
            halfEnd.delete(0, halfEnd.length());
        }
    }

    /**
     * 0111001 ^ ((1 << 7) - 1) = 1000110
     * 1000110就是0111001的invert()值
     */
    public static int getXor(int t, int n) {
        int one = (1 << t) - 1;
        return n ^ one;
    }

    /*
        n = 3 , t = t * 2 + 1;
        n = 4, (t * 2 + 1) * 2 + 1 = t*2*2 + 1*2 + 1
        n = 5, (t*2*2 + 2 + 1) * 2 + 1 = t*2*2*2 + 2*2 +  1*2 + 1
        n = 6, (t*2*2*2 + 2*2 +  1*2 + 1) * 2 + 1 = t*2*2*2*2 + 2*2*2 +  2*2 + 2 + 1
    */
    public static int getT(int n) {
        if (n == 1 || n == 2) return (n - 1)*2 + 1;
        int t2 = 3;
        int times = n - 2;
        int res = 0;
        res += t2*Math.pow(2, times);
        int k = 0;
        while (k < times) {
            res += Math.max(2, k - 1);
            k++;
        }
        return res;
    }

    /*
    public static char findKthBit2(int n, int k) {
        int cnt = 1;
        String S1 = "0";
        if (n == 1) return S1.charAt(0);
        StringBuffer sb = new StringBuffer(S1);
        while (cnt < n) {
            cnt++;
            StringBuffer rev = invert(sb);
            rev = rev.reverse();
            sb = sb.append("1").append(rev);
        }
        return sb.charAt(k - 1);
    }

    public static StringBuffer invert(StringBuffer s) {
        int N = s.length();
        String xor = "1".repeat(N);
        BigInteger bi = new BigInteger(new String(s), 2);
        BigInteger bj = new BigInteger(xor, 2);
        BigInteger var = bi.xor(bj);
        return new StringBuffer(var.toString(2));
    }

     */
}
