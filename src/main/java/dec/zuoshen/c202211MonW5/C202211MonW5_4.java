package dec.zuoshen.c202211MonW5;



/**
 * 力扣：400题
 * https://leetcode.cn/problems/nth-digit/
 * 题解：
 * https://leetcode.cn/problems/nth-digit/solutions/2002965/guan-cha-mo-ni-by-ann-oa-rr5x/?q=%E6%A8%A1%E6%8B%9F&orderBy=most_relevant&languageTags=java
 */
public class C202211MonW5_4 {

    public static void main(String[] args) {
        System.out.println(findNthDigit2(11));
    }

    public static int findNthDigit3(int n) {
        int len = 1;
        long count = 9;
        int start = 1;

        while (n > len * count) {
            n -= len * count;
            len += 1;
            count *= 10;
            start *= 10;
        }
        start += (n - 1) / len;
        String s = Integer.toString(start);
        return Character.getNumericValue(s.charAt((n - 1) % len));
    }

    public static final long[] under = new long[] {
            0L, //0位数一共能解决几个位
            9L,  //1位数一共能解决几个位
            189L, //2位数一共能解决几个位
            2889L, //3位数一共能解决几个位
            38889L, //4位数一共能解决几个位
            488889L, //5位数一共能解决几个位
            5888889L, //6位数一共能解决几个位
            68888889L, //7位数一共能解决几个位
            788888889L, //8位数一共能解决几个位
            8888888889L, //9位数一共能解决几个位
            98888888889L  //10位数一共能解决几个位
        };

    public static final int[] help = new int[]{
            0,
            1,
            10,
            100,
            1000,
            10000,
            100000,
            1000000,
            10000000,
            100000000,
            1000000000 };

    public static int findNthDigit(int n) {
        int len = 0;
        for (int i = 1; i < under.length; i++) {
            if (under[i] >= 0) {
                len = i;
                break;
            }
        }
        //算出几位够用
        return number(0, len, help[len], help[len], (int)(n - under[len - 1]));
    }

    /**
     *
     * @param path
     * 5 1 6 4 3
     * 3 4 6 1 5
     *
     * 第  5 4 3 2 1 位分别是：
     *     3 4 6 1 5
     *
     * 1: 3 4 6 1 5 / 10 % 10 -> 5
     * 2: 3 4 6 1 5 / 100 % 10 -> 1
     * 3: 3 4 6 1 5 / 1000 % 10 -> 6
     * 4: 3 4 6 1 5 / 10000 % 10 -> 4
     * 5: 3 4 6 1 5 / 100000 % 10 -> 3
     * 即help数组来完成
     * @param len
     * n -> 5位数  len = 5  固定
     * @param offset
     * offset : 10000 目前要决定的是高1位
     *           1000 目前要决定的是高2位
     *            100 目前要决定的是高3位
     *             10 目前要决定的是高4位
     *              1 目前要决定的是高5位
     *  可变参数
     * @param all
     *     len = 5
     *     all = 10000
     *     len = 4
     *     all = 1000
     *
     * 是个固定参数
     * @param nth
     * 第几个
     *
     * @return
     */
    public static int number(int path, int len, int offset, int all, int nth) {
        if (offset == 0) {
            // 5 3 2 1 6
            // path  6 1 2 3 5
            //       5 4 3 2 1 (高)
            return (path / help[nth]) % 10;
        } else {
            // _ _ ? _ _
            int cur = 0;
            int minus = 0;
            // i 是开始尝试的数字，i是最高位，i从1开始；i不是最高位，i从0开始
            // 股数： j = 1,2,3,4
            // 开头数字往高里走，股数也往高里走
            for (int i = offset == all ? 1 : 0, j = 1; i <= 9 ; i++, j++) {
                //搞定了多少
                long under = (long)j * len * offset;
                if (under >= nth) {
                    cur = i;
                    break;
                }
                // < i不要
                minus = (int)under;
            }
            //算出几位数够用
            //5位数够用
            //nth 减去 1~4位所有的整数，这就是帮忙搞定的数字个数
            return number(cur * (all / offset) + path, len, offset / 10, all, nth - minus);
        }
    }


    public static int findNthDigit2(int n) {
        if (n == 0) return 0;
        int k = 0;
        for (int i = 0; i < under.length; i++) {
            if (n <= under[i]) {
                k = i;
                break;
            }
        }
        long startBit =
                (n - under[k - 1]) % k == 0 ? (n - under[k - 1]) / k : (n - under[k - 1]) / k + 1;
        int aim = (int)Math.pow(10, k - 1) - 1 + (int)startBit;
        char[] chars = String.valueOf(aim).toCharArray();
        int idx = (int)Math.max(0, (n - under[k - 1] - 1) % k);
        return Character.getNumericValue(chars[idx]);
    }

}
