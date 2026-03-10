package od2024;

import java.io.BufferedInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;

/**
 * 题目路径：
 * F:\桌面20231206\华为OD\1\odnew\od\2023-5月之后更新（5、6、7月）\2023-5月之后更新（5、6、7月）\5月后新100A（更到7月3）
 * 第一题 AI面板识别
 *
 * 题目描述
 * AI识别到面板上有N（1 ≤ N ≤ 100）个指示灯，灯大小一样，任意两个之间无重叠。
 *
 * 由于AI识别误差，每次别到的指示灯位置可能有差异，以4个坐标值描述AI识别的指示灯的大小和位置(左上角x1,y1，右下角x2,y2)，
 *
 * 请输出先行后列排序的指示灯的编号，排序规则：
 *
 * 每次在尚未排序的灯中挑选最高的灯作为的基准灯，
 * 找出和基准灯属于同一行所有的灯进行排序。两个灯高低偏差不超过灯半径算同一行（即两个灯坐标的差 ≤ 灯高度的一半）。
 * 输入描述
 * 第一行为N，表示灯的个数
 * 接下来N行，每行为1个灯的坐标信息，格式为：
 *
 * 编号 x1 y1 2 y2
 *
 * 编号全局唯一
 * 1 ≤ 编号 ≤ 100
 * 0 ≤ x1 < x2 ≤ 1000
 * 0  ≤  y1 < y2 ≤ 1000
 * 输出描述
 * 排序后的编号列表，编号之间以空格分隔
 *
 * 用例
 * 输入	5
 * 1 0 0 2 2
 * 2 6 1 8 3
 * 3 3 2 5 4
 * 5 5 4 7 6
 * 4 0 4 2 6
 * 输出	1 2 3 4 5
 * 说明
 */
public class Class004 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(new BufferedInputStream(System.in));
        String s = scan.nextLine();
        int k = Integer.parseInt(s);
        int [][]arr = new int[k][5];
        PriorityQueue<int[][]> pq = new PriorityQueue<>((a, b) -> a[1][1] - b[1][1]);
        Map<int[][], Integer> map = new HashMap<>();
        for (int i = 0; i < k; i++) {
            String line = scan.nextLine();
            String[] str = line.split(" ");
            for (int j = 0; j < str.length; j++) {
                arr[i][j] = Integer.parseInt(str[j]);
            }
            int[][] cur = new int[][]{{arr[i][1], arr[i][2]}, {arr[i][3], arr[i][4]}};
            pq.add(cur);
            map.put(cur, arr[i][0]);
        }
        PriorityQueue<int[]> pq2 = new PriorityQueue<>((a, b) -> a[1] == b[1] ? a[0] - b[0] : a[1] - b[1]);
        int r = (arr[0][4] - arr[0][2]) / 2;
        int last[][] = pq.peek();
        int lastpointLine = last[1][1] - r;
        while (!pq.isEmpty()) {
            int[][] cur = pq.poll();
            int pointLine = cur[1][1] - r;
            if (pointLine - lastpointLine <= r) {
                pq2.add(new int[]{map.get(cur), lastpointLine});
            } else {
                pq2.add(new int[]{map.get(cur), pointLine});
            }
            lastpointLine = pointLine;
        }
        while (!pq2.isEmpty()) {
            int[] c = pq2.poll();
            System.out.println(c[0]);
        }
    }
}
