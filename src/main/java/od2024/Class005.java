package od2024;

import java.io.BufferedInputStream;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * 题目路径：
 * F:\桌面20231206\华为OD\1\odnew\od\2023-5月之后更新（5、6、7月）\2023-5月之后更新（5、6、7月）\5月后新100A（更到7月3）
 * 第二题  阿里巴巴找黄金宝箱(I)
 *
 * 题目描述
 * 一贫如洗的樵夫阿里巴巴在去砍柴的路上，无意中发现了强盗集团的藏宝地，藏宝地有编号从0~N的箱子，每个箱子上面贴有一个数字，箱子中可能有一个黄金宝箱。
 * 黄金宝箱满足排在它之前的所有箱子数字和等于排在它之后的所有箱子数字之和；
 * 第一个箱子左边部分的数字和定义为0；最后一个箱子右边部分的数字和定义为0.
 * 请帮阿里巴巴找到黄金宝箱，输出第一个满足条件的黄金宝箱编号，如果不存在黄金宝箱，请返回-1。
 *
 * 输入描述
 * 箱子上贴的数字列表，使用逗号分隔，例如1，-1，0
 * 宝箱的数量不小于1个，不超过10000
 * 宝箱上贴的数值范围不低于-1000，不超过1000
 *
 * 输出描述
 * 第一个黄金宝箱的编号
 *
 * 用例
 * 输入	2,5,-1,8,6
 * 输出	3
 * 说明
 * 下标3之前的数字和为：2 + 5 + -1 = 6
 * 下标3之后的数字和为：6 = 6
 *
 * 输入	8,9
 * 输出	-1
 * 说明	不存在符合要求的位置
 * 输入	11
 * 输出	0
 * 说明
 * 下标0之前的数字和为：0
 * 下标0之后的数字和为：0
 */
public class Class005 {

    public static void main(String[] args) {
        Set<String> set = new HashSet<>();

        Scanner scan = new Scanner(new BufferedInputStream(System.in));
        String s = scan.nextLine();
        String[] k = s.split(",");
        int N = k.length;
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(k[i]);
        }
        long sum = 0l;
        for (int i = 0; i < N; i++) {
            sum += arr[i];
        }
        int ans = -1;
        long left = 0l, right = sum - arr[0];
        for (int i = 0; i < N; i++) {
            if (i >= 1) {
                left += arr[i - 1];
                right -= arr[i];
                if (left == right) {
                    ans = i;
                    break;
                }
            }
        }
        ans = left == right ? 0 : ans;
        System.out.println(ans);
    }



}
