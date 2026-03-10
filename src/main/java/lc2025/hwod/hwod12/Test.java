package lc2025.hwod.hwod12;

import java.util.HashMap;
import java.util.Scanner;
/*
public class Test {

/**
 * 题目描述：
 * https://www.nowcoder.com/practice/70447f4800ae4749ba8b446cd4f69a13?tpId=390&tqId=11583647&sourceUrl=%2Fexam%2Foj%2Fta%3FtpId%3D37
 */
/*
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextInt()) {
            int N = in.nextInt();
            int M = in.nextInt();
            int []C = new int[N];
            for (int i = 0; i < N; i++) {
                C[i] = in.nextInt();
            }
            int B[] = new int[M];
            int S[] = new int[M];
            for (int i = 0; i < M; i++) {
                B[i] = in.nextInt();
                S[i] = in.nextInt();
            }
            int total = 0, peak = 0, t = 0;
            HashMap<Integer, Integer> map = new HashMap<>();
            for (int j = 0; j < B.length; j++) {
                for (int i = 0; i < C.length; i++) {
                    if ((C[i] - S[j]) % B[j] == 0) {
                        total++;
                        t = (C[i] - S[j]) / B[j];
                        if (map.isEmpty() || !map.containsKey(t)) {
                            map.put(t, 1);
                        } else {
                            int cnt = map.get(t);
                            map.put(t, cnt + 1);
                        }
                    }
                }
                System.out.println(total + "," + peak);
            }
        }
    }



}
*/

import java.util.*;

 class Main {

     public static void main(String[] args) {
         Scanner in = new Scanner(System.in);
         while(in.hasNextLine()) {
             int N = in.nextInt();
             int arr[] = new int[N];
             Map<Integer, List<Integer>> map = new HashMap<>();
             for (int i = 0; i < N; i++) {
                 arr[i] = in.nextInt();
                 if (map.containsKey(arr[i])) {
                     List<Integer> list = map.get(arr[i]);
                     list.add(i);
                     map.put(arr[i], list);
                 } else  {
                     List<Integer> list = new ArrayList<>();
                     list.add(i);
                     map.put(arr[i], list);
                 }
             }
             Arrays.sort(arr);
             int ans = 0;
             int i = N - 1, j = N - 2;
             while (i >= 0 && j >= 0) {
                 int add = arr[i] ^ arr[j];
                 if(map.containsKey(add)) {
                     ans += add;
                     mapremove(add,map);
                     mapremove(arr[i],map);
                     mapremove(arr[j],map);
                     i -= 2;
                     j -= 2;
                 } else {
                     
                 }
             }
             System.out.println(ans);
         }
     }

     public static void mapremove(int k, Map<Integer, List<Integer>> map) {
         List<Integer> ids = map.get(k);
         ids.remove(0);
         if (ids.isEmpty()) {
             map.remove(k);
         }
     }

     /*
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();
        int M = in.nextInt();

        int[] C = new int[N];
        for (int i = 0; i < N; i++) {
            C[i] = in.nextInt();
        }

        // 压缩成唯一值列表和频次列表
        List<Integer> valList = new ArrayList<>();
        List<Integer> cntList = new ArrayList<>();
        int curVal = C[0];
        int curCnt = 1;
        for (int i = 1; i < N; i++) {
            if (C[i] == curVal) {
                curCnt++;
            } else {
                valList.add(curVal);
                cntList.add(curCnt);
                curVal = C[i];
                curCnt = 1;
            }
        }
        valList.add(curVal);
        cntList.add(curCnt);

        int[] vals = new int[valList.size()];
        int[] cnts = new int[cntList.size()];
        for (int i = 0; i < vals.length; i++) {
            vals[i] = valList.get(i);
            cnts[i] = cntList.get(i);
        }
        long maxVal = vals[vals.length - 1];

        StringBuilder sb = new StringBuilder();
        for (int j = 0; j < M; j++) {
            int B = in.nextInt();
            int S = in.nextInt();

            if (B == 0) {
                int idx = Arrays.binarySearch(vals, S);
                if (idx >= 0) {
                    int count = cnts[idx];
                    sb.append(count).append(" ").append(count).append("\n");
                } else {
                    sb.append("0 0\n");
                }
            } else if (B == 1) {
                int target = 1 + S;
                int idx = Arrays.binarySearch(vals, target);
                if (idx >= 0) {
                    int count = cnts[idx];
                    sb.append(count).append(" ").append(count).append("\n");
                } else {
                    sb.append("0 0\n");
                }
            } else {
                long total = 0;
                long peak = 0;
                long cur = B;
                while (true) {
                    long val = cur + S;
                    if (val > maxVal) {
                        break;
                    }
                    int idx = Arrays.binarySearch(vals, (int) val);
                    if (idx >= 0) {
                        int count = cnts[idx];
                        total += count;
                        if (count > peak) {
                            peak = count;
                        }
                    }
                    // 检查下一轮是否会超出范围
                    if (cur > (maxVal - S) / B) {
                        break;
                    }
                    cur *= B;
                }
                sb.append(total).append(" ").append(peak).append("\n");
            }
        }
        System.out.print(sb.toString());
        in.close();
    }

      */
}