package dec.zuoshen.c202211MonW5;


import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * 给定一个数组components,长度为A
 * components[i] = j, 代表i类型的任务需要耗时j
 * 给定一个二维数组orders，长度为M
 * orders[i][0]代表i号订单下单时间
 * orders[i][1]代表i号订单是哪种类型的任务，毫无疑问orders[i][1] < A
 * 一开始所有的流水线都在0时刻待命
 * 给定一个正数nums，表示流水线的数量，流水线编号为0 ~ nums-1
 * 每个流水线可以承接任何类型的任务，耗时就是components数组给定的
 * 每一个订单开始执行的时间不能早于下单时间
 * 如果有多个流水线都可以执行当前订单，选择编号最小的流水线
 * 根据上面说的任务执行细节，去依次完成所有的订单
 * 返回长度为M的数组ans，也就是和orders等长
 * ans[i][0]代表i号订单是由哪条流水线执行的
 * ans[i][1]代表i号订单的完成时间
 * 1 <= A <= 10^5
 * 1 <= M <= 10^5
 * 1 <= nums <= 10^5
 * 1 <= 时间数值 <= 10^5
 */
public class C202211MonW5_1 {


    /**
     * 我的代码
     * 老师的代码在下面
     * components : [5 2 1 7]
     *               0 1 2 3
     * orders: [100, 0]  [200, 1]
     *            0         1
     * nums = 7
     *        0 1 2 ... 6
     */
    public int[][] getMinTime(int[] components, int[][]orders, int nums) {
        int M = orders.length;
        int[][] ans = new int[M][M];
        // 只根据编号进行排序
        PriorityQueue<int[]> freeQueue = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < nums; i++) {
            //i : 编号； 0 ： 能够开始工作的时间点
            freeQueue.add(new int[]{i, 0});
        }
        // 根据唤醒时间来排序，如果唤醒时间相同，按编号排序
        // 因为freeQueue和workingQueue的排序机制不一样，所以需要两个堆
        PriorityQueue<int[]> workingQueue = new PriorityQueue<>((a, b) ->
                a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]
                );
        for (int i = 0; i < M; i++) {
            int cur[] = !freeQueue.isEmpty() ? freeQueue.poll() : workingQueue.poll();
            ans[i][0] = cur[0];
            // cur[1]，能取到的最早释放的流水线，能够开始工作的时间点
            // orders[i][0]，该任务下单的时间点
            ans[i][1] = Math.max(cur[1], orders[i][0]) + components[orders[i][1]];
            workingQueue.add(new int[]{ans[i][1], ans[i][0]});
        }
        return ans;
    }

    /**
     * 老师的代码
     */
    public int[][] times2(int nums, int[] components, int[][]orders) {
        int n = orders.length;
        //睡眠堆
        PriorityQueue<Line> sleepLines = new PriorityQueue<>(new WakeUpComparator());
        //可用堆
        PriorityQueue<Line> canUseLines = new PriorityQueue<>(new IndexComparator());
        for (int i = 0; i < nums; i++) {
            canUseLines.add(new Line(0, i));
        }
        int ans[][] = new int[n][2];
        for (int i = 0; i < n; i++) {
            int startTime = orders[i][0];
            int jobType = orders[i][1];
            //当前订单在start时刻下单，所有唤醒时间比time早的流水线全可以考虑
            while (!sleepLines.isEmpty() && sleepLines.peek().time <= startTime) {
                canUseLines.add(sleepLines.poll());
            }
            //如果可用流水线不存在
            //比如，2条流水线
            //第0个订单，1时刻开始，用时100w，流水线A在1+100万时刻醒来
            //第1个订单，2时刻开始，用时100w，流水线B在2+100万时刻醒来
            //轮到第三个订单，3时刻开始，用时100w
            //会发现可用的流水线已经没有了，此时需要等到流水线A在100万+1时刻醒来，做当前订单
            Line use = null;
            if (canUseLines.isEmpty()) {
                //如果当前时刻，可以使用的流水线不存在，需要等到可以唤醒最早的那个
                //如果可以唤醒的最早流水线，不止一个
                //选编号小的，看比较器的注释
                use = sleepLines.poll();
                ans[i][1] = use.time + components[jobType];
            } else {
                //如果当前时刻，可以使用的流水线存在，需要使用编号最小的
                use = canUseLines.poll();
                ans[i][1] = startTime + components[jobType];
            }
            ans[i][0] = use.index;
            use.time = ans[i][1];
            sleepLines.add(use);
        }
        return ans;
    }

    class Line {
        public int time;
        public int index;
        public Line(int t, int i) {
            this.time = t;
            this.index = i;
        }
    }

    class WakeUpComparator implements Comparator<Line> {
        /**
         * 谁能早醒谁在前
         * 醒来时间一样，编号小的在前
         * 为什么要考虑编号，看上面的注释
         * 如果可以使用的流水线不存在
         * 那要使用最早唤醒的那个流水线来执行当前订单
         * 但是如果最早唤醒的流水线不止一个，还是要选编号小的
         */
        @Override
        public int compare(Line o1, Line o2) {
            return o1.time == o2.time ? o1.index - o2.index : o1.time - o2.time;
        }
    }

    class IndexComparator implements Comparator<Line> {
        /**
         * 谁能早醒谁在前
         * 醒来时间一样，编号小的在前
         * 为什么要考虑编号，看上面的注释
         * 如果可以使用的流水线不存在
         * 那要使用最早唤醒的那个流水线来执行当前订单
         * 但是如果最早唤醒的流水线不止一个，还是要选编号小的
         */
        @Override
        public int compare(Line o1, Line o2) {
            return o1.index - o2.index;
        }
    }
}


