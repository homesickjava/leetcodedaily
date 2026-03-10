package lc2026.lc202603;

class Class1888 {

    public static void main(String[] args) {
        System.out.println(minFlips("01001001101"));
    }

    public static int minFlips(String s) {
        int n = s.length();
        String sDouble = s + s; // 构造双倍长度字符串，处理循环移位
        int minFlips = Integer.MAX_VALUE;

        // 计算与模式0和模式1的差异数
        int diff0 = 0, diff1 = 0; // diff0: 当前窗口与模式0的差异数，diff1: 与模式1的差异数

        // 初始化第一个窗口（前n个字符）的差异数
        for (int i = 0; i < n; i++) {
            char c = sDouble.charAt(i);
            // 模式0：偶数位应为0，奇数位应为1
            if (i % 2 == 0) {
                if (c != '0') diff0++;
                if (c != '1') diff1++;
            } else {
                if (c != '1') diff0++;
                if (c != '0') diff1++;
            }
        }
        minFlips = Math.min(diff0, diff1);

        // 滑动窗口遍历剩余部分
        for (int i = n; i < 2 * n; i++) {
            // 移除左边界字符的影响
            char leftChar = sDouble.charAt(i - n);
            int leftIdx = i - n;
            if (leftIdx % 2 == 0) {
                if (leftChar != '0') diff0--;
                if (leftChar != '1') diff1--;
            } else {
                if (leftChar != '1') diff0--;
                if (leftChar != '0') diff1--;
            }

            // 添加右边界字符的影响
            char rightChar = sDouble.charAt(i);
            int rightIdx = i;
            if (rightIdx % 2 == 0) {
                if (rightChar != '0') diff0++;
                if (rightChar != '1') diff1++;
            } else {
                if (rightChar != '1') diff0++;
                if (rightChar != '0') diff1++;
            }

            // 更新最小值
            minFlips = Math.min(minFlips, Math.min(diff0, diff1));
        }

        return minFlips;
    }
}

