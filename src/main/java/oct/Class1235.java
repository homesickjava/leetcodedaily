package oct;

import java.util.*;

public class Class1235 {

    public static void main(String[] args) {
        int []st = new int[]{1,2,3,4,6};
        int []et = new int[]{3,5,10,6,9};
        int []pr = new int[]{20,20,100,70,60};
        System.out.println(jobScheduling(st, et, pr));
    }

    public static int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int jobs[][] = new int[n][];
        for (int i = 0; i < n; i++) {
            jobs[i] = new int[]{startTime[i], endTime[i], profit[i]};
        }
        Arrays.sort(jobs, (a,b) -> a[1] - b[1]); //按照结束时间排序
        int dp[] = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int k = binarySearch(jobs, i - 1, jobs[i - 1][0]);
            dp[i] = Math.max(dp[i - 1], dp[k] + jobs[i - 1][2]);
        }
        return dp[n];
    }

    public static int binarySearch(int[][] jobs, int right, int target) {
        int left = 0;
        while (left < right) {
            int mid = left + ((right - left) >> 1);
            if (jobs[mid][1] > target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static int jobScheduling2(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        PriorityQueue<MyPTJob> queue = new PriorityQueue<>(new PriorityComparator());
        for (int i = 0; i < n; i++) {
            MyPTJob job = new MyPTJob();
            job.startTime = startTime[i];
            job.endTime = endTime[i];
            job.profit = profit[i];
            queue.add(job);
        }
        int max = 0;
        MyPTJob job = queue.poll();
        List<int []> elapseTime = new ArrayList<>();
        int et = job.endTime;
        int st = job.startTime;
        int sum = job.profit;
        elapseTime.add(new int[]{st, et});
        while (!queue.isEmpty()) {
            MyPTJob cur = queue.poll();
            boolean f = false;
            for (int i = 0; i < elapseTime.size(); i++) {
                st = elapseTime.get(i)[0];
                et = elapseTime.get(i)[1];
                if (cur.endTime <= st || cur.startTime >= et) {
                    continue;
                } else {
                    f = true;
                    break;
                }
            }
            if (!f) {
                sum += cur.profit;
                elapseTime.add(new int[]{cur.startTime, cur.endTime});
                max = Math.max(max, sum);
            } else {
                max = Math.max(max, cur.profit);
            }
        }
        return max;
    }

    static class MyPTJob {
        int startTime;
        int endTime;
        int profit;
    }

    //按时薪降序排列
    static class PriorityComparator implements Comparator<MyPTJob> {
        @Override
        public int compare(MyPTJob o1, MyPTJob o2) {
            int per1 = o1.profit / (o1.endTime - o1.startTime);
            int per2 = o2.profit / (o2.endTime - o2.startTime);
            return per2 - per1;
        }
    }
}
