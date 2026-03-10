package j202401.hwod;

import java.io.*;
import java.util.PriorityQueue;
import java.util.Scanner;

/**
 * 给定坐标轴上的一组线段，线段的起点和终点均为整数并且长度不小于1，请你从中找到最少数量的线段，这些线段可以覆盖住所有线段。
 * 输入描述
 * 第一行输入为所有线段的数量，不超过10000，后面每行表示一条线段，格式为”x,y”，x和y 分别表示起点和终点，取值范围是[-10^5，10^5]。输出描述
 * 最少线段数量，为正整数。
 * 输入
 * 3
 * 1,4
 * 2,5
 * 3,6
 * 输出
 * 2
 */
public class Segment {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new BufferedInputStream(System.in));
        String s = sc.next();
        int N = Integer.parseInt(s);
        int nums[][] = new int[N][2];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
        for (int i = 0; i < N; i++) {
            nums[i][0] = Integer.parseInt(sc.next());
            nums[i][1] = Integer.parseInt(sc.next());
            pq.add(new int[nums[i][0]]);
        }
        int n = nums.length, min = 0, max = 0;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i][0] > nums[i - 1][1]) {
                System.out.println(ans);
                return;
            } else if (nums[i][1] < nums[i - 1][1]) {
                continue;
            }
        }



    }
}
