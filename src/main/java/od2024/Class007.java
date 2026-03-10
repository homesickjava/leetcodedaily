package od2024;

import java.io.BufferedInputStream;
import java.util.*;

/**
 * F:\桌面20231206\华为OD\1\odnew\od\2023-5月之后更新（5、6、7月）\2023-5月之后更新（5、6、7月）\5月后新100A（更到7月3）
 * 阿里巴巴找黄金宝箱(III)
 *
 * 题目描述
 * 一贫如洗的樵夫阿里巴巴在去砍柴的路上，无意中发现了强盗集团的藏宝地，藏宝地有编号从0-N的箱子，每个箱子上面贴有一个数字。
 * 阿里巴巴念出一个咒语数字，查看宝箱是否存在两个不同箱子，这两个箱子上贴的数字相同，同时这两个箱了的编号之差的绝对值小于等于咒语数字，
 * 如果存在这样的一对宝箱，请返回最先找到的那对宝箱左边箱子的编号，如果不存在则返回-1.
 * 输入描述
 * 第一行输入一个数字字串，数字之间使用逗号分隔，例如: 1,2,3,1
 * 1 ≤ 字串中数字个数 ≤ 100000
 * -100000 ≤ 每个数字值 ≤ 100000
 * 第二行输入咒语数字，例如: 3
 * 1 ≤ 咒语数字 ≤ 100000
 * 输出描述
 * 存在这样的一对宝箱，请返回最先找到的那对宝箱左边箱子的编号，如果不存在则返回-1
 *
 * 用例
 * 输入	6,3,1,6
 * 3
 * 输出	1
 * 说明	无
 *
 * 输入	5,6,7,5,6,7
 * 2
 * 输出	0
 * 说明	无
 */
public class Class007 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(new BufferedInputStream(System.in));
        String s = scan.nextLine();
        String[] k = s.split(",");
        int N = k.length;
        int[] arr = new int[N];
        Map<Integer, Integer> map = new HashMap<>();
        int max = scan.nextInt();
        int ans = -1;
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(k[i]);
            if (map.containsKey(arr[i])) {
                int dist = Math.abs(i - map.get(arr[i]));
                if (dist <= max) {
                    ans = map.get(arr[i]);
                    break;
                }
            } else {
                map.put(arr[i], i);
            }
        }
        System.out.println(ans);
    }

}
