package lc2025.lc202509;

import java.util.*;

public class MaxSubarrayValueSum {

    public int maxSubarrayValueSum(int[] nums, int k) {
        int n = nums.length;
        SparseTable st = new SparseTable(nums);

        // 使用最大堆来存储候选子数组
        PriorityQueue<Subarray> heap = new PriorityQueue<>((a, b) -> b.value - a.value);
        Set<String> visited = new HashSet<>();

        // 初始状态：整个数组
        int initialValue = st.queryValue(0, n - 1);
        heap.offer(new Subarray(0, n - 1, initialValue));
        visited.add(0 + "," + (n - 1));

        int result = 0;
        int count = 0;

        while (!heap.isEmpty() && count < k) {
            Subarray current = heap.poll();
            result += current.value;
            count++;

            int L = current.left;
            int R = current.right;

            // 生成新的子数组：去掉左端点
            if (L + 1 <= R) {
                String key1 = (L + 1) + "," + R;
                if (!visited.contains(key1)) {
                    int value1 = st.queryValue(L + 1, R);
                    heap.offer(new Subarray(L + 1, R, value1));
                    visited.add(key1);
                }
            }

            // 生成新的子数组：去掉右端点
            if (L <= R - 1) {
                String key2 = L + "," + (R - 1);
                if (!visited.contains(key2)) {
                    int value2 = st.queryValue(L, R - 1);
                    heap.offer(new Subarray(L, R - 1, value2));
                    visited.add(key2);
                }
            }
        }

        return result;
    }

    // 子数组类
    class Subarray {
        int left;
        int right;
        int value;

        Subarray(int left, int right, int value) {
            this.left = left;
            this.right = right;
            this.value = value;
        }
    }

    public static void main(String[] args) {
        MaxSubarrayValueSum solution = new MaxSubarrayValueSum();
        int[] nums = {4, 2, 5, 1};
        int k = 4;
        System.out.println("最大总值: " + solution.maxSubarrayValueSum(nums, k)); // 应该是15
    }
}

class SparseTable {
    private int[][] stMax;  // 最大值稀疏表
    private int[][] stMin;  // 最小值稀疏表
    private int[] log;      // 预计算对数表
    private int n;          // 数组长度

    // 构造函数，构建稀疏表
    public SparseTable(int[] arr) {
        n = arr.length;
        precomputeLog();
        buildSparseTable(arr);
    }

    // 预计算对数表，用于快速计算log2
    private void precomputeLog() {
        log = new int[n + 1];
        log[1] = 0;
        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }
    }

    // 构建稀疏表
    private void buildSparseTable(int[] arr) {
        int k = log[n] + 1;

        // 初始化最大值稀疏表
        stMax = new int[n][k];
        for (int i = 0; i < n; i++) {
            stMax[i][0] = arr[i];  // 长度为1的区间
        }

        // 初始化最小值稀疏表
        stMin = new int[n][k];
        for (int i = 0; i < n; i++) {
            stMin[i][0] = arr[i];  // 长度为1的区间
        }

        // 动态规划构建稀疏表
        for (int j = 1; j < k; j++) {
            for (int i = 0; i + (1 << j) <= n; i++) {
                stMax[i][j] = Math.max(stMax[i][j-1], stMax[i + (1 << (j-1))][j-1]);
                stMin[i][j] = Math.min(stMin[i][j-1], stMin[i + (1 << (j-1))][j-1]);
            }
        }
    }

    // 查询区间 [L, R] 的最大值
    public int queryMax(int L, int R) {
        int j = log[R - L + 1];
        return Math.max(stMax[L][j], stMax[R - (1 << j) + 1][j]);
    }

    // 查询区间 [L, R] 的最小值
    public int queryMin(int L, int R) {
        int j = log[R - L + 1];
        return Math.min(stMin[L][j], stMin[R - (1 << j) + 1][j]);
    }

    // 查询区间 [L, R] 的值（最大值-最小值）
    public int queryValue(int L, int R) {
        return queryMax(L, R) - queryMin(L, R);
    }

    // 测试示例
    public static void main(String[] args) {
        int[] nums = {3, 2, 4, 5, 1, 6, 2};
        SparseTable st = new SparseTable(nums);

        // 测试查询
        System.out.println("数组: " + Arrays.toString(nums));
        System.out.println("区间 [1,4] 的最大值: " + st.queryMax(1, 4)); // 应该是5
        System.out.println("区间 [1,4] 的最小值: " + st.queryMin(1, 4)); // 应该是1
        System.out.println("区间 [1,4] 的值: " + st.queryValue(1, 4));   // 应该是4

        System.out.println("区间 [0,6] 的最大值: " + st.queryMax(0, 6)); // 应该是6
        System.out.println("区间 [0,6] 的最小值: " + st.queryMin(0, 6)); // 应该是1
        System.out.println("区间 [0,6] 的值: " + st.queryValue(0, 6));   // 应该是5
    }
}