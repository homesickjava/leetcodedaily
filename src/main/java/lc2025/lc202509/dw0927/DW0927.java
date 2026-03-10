package lc2025.lc202509.dw0927;

import common.Graph;

import java.util.*;

public class DW0927 {

    public static void main(String[] args) {
        System.out.println(majorityFrequencyGroup("asrhyrmzhcehcydmrmce"));
//        int costs[] = new int[]{5,1,6,2};
//        System.out.println(climbStairs(4, costs));
//        System.out.println(distinctPoints("UU", 1));
//        int[] nums = new int[]{287809739,952274813,827152976,649787031,584013741,229304839,907067154,320941008};
//        int[][] swaps = new int[][]{{1,4},{2,4},{0,5},{5,6},{3,6},{6,7},{2,7}};
//        System.out.println(maxAlternatingSum(nums,swaps));
    }


    public static long maxAlternatingSum(int[] nums, int[][] swaps) {
        int n = nums.length;
        // 并查集
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (int[] swap : swaps) {
            int a = find(parent, swap[0]);
            int b = find(parent, swap[1]);
            if (a != b) parent[a] = b;
        }
        // 分组
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }
        long sum = 0;
        for (List<Integer> group : groups.values()) {
            Map<Integer, Integer> map = new TreeMap<>();
            for (Integer i : group) {
                map.put(i, nums[i]);
            }
            boolean[] visited = new boolean[n];
            List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
            list.sort((a, b) -> b.getValue() - a.getValue());
            int k = list.size() - 1;
            for (Map.Entry<Integer, Integer> entry : list) {
                int idx = entry.getKey();
                int swap = 0;
                if (idx % 2 == 1) {
                    while (k >= 0) {
                        swap = list.get(k).getKey();
                        if (swap % 2 == 0 && !visited[swap] && map.get(idx) > map.get(swap)) {
                            break;
                        }
                        k--;
                    }
                    if (k >= 0) {
                        int temp = nums[swap];
                        nums[swap] = nums[idx];
                        nums[idx] = temp;
                        visited[swap] = true;
                        visited[idx] = true;
                        k--;
                    }
                }
            }
            // 计算交错和
            for (Map.Entry<Integer, Integer> entry : list) {
                int i = entry.getKey();
                sum += (i % 2 == 0 ? nums[i] : -nums[i]);
            }
        }
        return sum;
    }

    private static int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }

    public static long maxAlternatingSum2(int[] nums, int[][] swaps) {
        int M = swaps.length, N = nums.length;
        if (M == 0) return getSum(nums);
        Graph graph = new Graph();
        graph = graph.createGraph(nums, swaps);
        List<PriorityQueue<int[]>> list = new ArrayList<>();
        List<Set<Integer>> list1 = new ArrayList<>();
        boolean visited[] = new boolean[N];
        Set<Integer> set = null;
        for (int i = 0; i < N; i++) {
            if (!visited[i]) {
                PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> (int)a[1]));
                set = new HashSet<>();
                graph.dfs(graph, i, pq, set, visited, nums);
                list.add(pq);
                list1.add(set);
            }
        }

        boolean visit[] = new boolean[N];

        Integer []id = new Integer[N];
        for (int i = 0; i < N; i++) {
            id[i] = i;
        }
        Arrays.sort(id, (a, b) -> nums[b] - nums[a]);

        for (int i = 0; i < N; i++) {
            if (id[i] % 2 == 1 && !visit[id[i]]) {
                outer:
                for (int j = 0; j < list.size(); j++) {
                    PriorityQueue<int[]> pq = list.get(j);
                    set = list1.get(j);
                    if (set != null && set.contains(id[i])) {
                        while (!pq.isEmpty()) {
                            int[] cur = pq.poll();
                            if (cur[0] % 2 == 0 && !visit[cur[0]] && cur[1] < nums[id[i]]) {
                                int tmp = nums[cur[0]];
                                nums[cur[0]] = nums[id[i]];
                                nums[id[i]] = tmp;
                                visit[cur[0]] = true;
                                visit[id[i]] = true;
                                break outer;
                            }
                        }
                    }
                }
            }
        }

        return getSum(nums);
    }

    public static long getSum(int[] nums) {
        long sum = 0;
        for (int i = 0, j = 1; i < nums.length && j < nums.length; i+=2, j+=2) {
            sum += nums[i];
            sum -= nums[j];
        }
        if (nums.length % 2 == 1) {
            sum += nums[nums.length - 1];
        }
        return sum;
    }

    static class Graph {
        public HashMap<Integer, Graph.Node> nodes;
        public HashSet<Graph.Edge> edges;
        public Graph() {
            nodes = new HashMap<>();
            edges = new HashSet<>();
        }
         class Node {
            public int value;
            public ArrayList<Graph.Node> nexts;
            public ArrayList<Graph.Edge> edges;
            public Node(int v, ArrayList<Graph.Node> nexts, ArrayList<Graph.Edge> edges) {
                this.value = v;
                this.nexts = nexts;
                this.edges = edges;
            }
        }
         class Edge {
            public Graph.Node from;
            public Graph.Node to;
            public Edge(Graph.Node from, Graph.Node to) {
                this.from = from;
                this.to = to;
            }
        }
        public Graph createGraph(int nums[], int[][] swaps) {
            Graph graph = new Graph();
            int N = nums.length;
            for (int i = 0; i < N; i++) {
                graph.nodes.put(i, new Graph.Node(i, new ArrayList<>(), new ArrayList<>()));
            }
            for (int i = 0; i < swaps.length; i++) {
                int from = swaps[i][0];
                int to = swaps[i][1];
                Graph.Node fromN = graph.nodes.get(from);
                Graph.Node toN = graph.nodes.get(to);
                Graph.Edge newEdge = new Graph.Edge(fromN, toN);
                fromN.nexts.add(toN);
                toN.nexts.add(fromN);
                fromN.edges.add(newEdge);
                graph.edges.add(newEdge);
            }
            return graph;
        }

        public void dfs(Graph graph, int startnode, PriorityQueue<int[]> pq, Set<Integer> set, boolean visited[], int[] nums) {
            Graph.Node node = graph.nodes.get(startnode);
            if (node == null) {
                return;
            }
            Stack<Graph.Node> stack = new Stack<>();
            stack.add(node);
            pq.add(new int[]{node.value, nums[node.value]});
            set.add(node.value);
            visited[node.value] = true;
            while (!stack.isEmpty()) {
                Graph.Node cur = stack.pop();
                visited[cur.value] = true;
                for (Graph.Node next : cur.nexts) {
                    if (!set.contains(next.value)) {
                        stack.push(cur);
                        pq.add(new int[]{next.value, nums[next.value]});
                        set.add(next.value);
                        visited[next.value] = true;
                        stack.push(next);
                    }
                }
            }
        }

        public int bfs(Graph.Node start, int n) {
            if (start == null) return -1;
            Queue<Graph.Node> queue = new LinkedList<>();
            HashSet<Graph.Node> set = new HashSet<>();
            queue.add(start);
            set.add(start);
            while (!queue.isEmpty()) {
                Graph.Node cur = queue.poll();
                for (Graph.Node next : cur.nexts) {
                    if (!set.contains(next)) {
                        set.add(next);
                        queue.add(next);
                    }
                }
//                if (cur.in == n - 1 && cur.out == 0) return cur.value;
            }
            return -1;
        }

    }

    public static int distinctPoints(String s, int k) {
        int N = s.length();
        if (k == N) return 1;
        int [][]dir = new int[2][2];
        dir[0][0] = -1; dir[0][1] = 1;
        dir[1][0] = -1; dir[1][1] = 1;
        int x = 0, y = 0;
        int l = 0, r = l + k;
        for (int i = l; i < r; i++) {
            char c = s.charAt(i);
            if (c == 'U' || c == 'D') {
                y += dir[0][c == 'D' ? 0 : 1];
            } else if (c == 'L' || c == 'R') {
                x += dir[1][c == 'L' ? 0 : 1];
            }
        }
        HashSet<String> set = new HashSet<>();
        set.add(new String(x + "," + y));
        while (l < r && r < s.length()) {
            char c = s.charAt(l);
            if (c == 'U' || c == 'D') {
                y -= dir[0][c == 'D' ? 1 : 0];
            } else if (c == 'L' || c == 'R') {
                x -= dir[1][c == 'L' ? 0 : 1];
            }
            l++;

            c = s.charAt(r);
            if (c == 'U' || c == 'D') {
                y += dir[0][c == 'D' ? 1 : 0];
            } else if (c == 'L' || c == 'R') {
                x += dir[1][c == 'L' ? 0 : 1];
            }
            r++;
            set.add(new String(x + "," + y));
        }
        return set.size();
    }

    public static int distinctPoints2(String s, int k) {
        int N = s.length();
        if (k == N) return 1;
        HashSet<String> set = new HashSet<>();
        for (int i = 0; i < N; i++) {
            int l = 0, r = l + k;
            while (l < r && r <= N) {
                StringBuilder tmp = new StringBuilder().append(s, 0, l);
                if (r < N) tmp.append(s, r, N);
                int []dir = new int[4];
                getFinalStr2(tmp.toString(), dir);
                StringBuilder sb = new StringBuilder();
                for (int m : dir) sb.append(m);
                set.add(sb.toString());
                l++;
                r++;
            }
        }
        return set.size();
    }

    public static void getFinalStr2(String s, int[] dir) {
        //dir[0] = U, dir[1] = D, dir[2] = L, dir[3] = R
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'U') {
                if (dir[1] > 0) {
                    dir[1]--;
                } else {
                    dir[0]++;
                }
            }
            if (s.charAt(i) == 'D') {
                if (dir[0] > 0) {
                    dir[0]--;
                } else {
                    dir[1]++;
                }
            }
            if (s.charAt(i) == 'L') {
                if (dir[3] > 0) {
                    dir[3]--;
                } else {
                    dir[2]++;
                }
            }
            if (s.charAt(i) == 'R') {
                if (dir[2] > 0) {
                    dir[2]--;
                } else {
                    dir[3]++;
                }
            }
        }
    }

    public static int climbStairs(int n, int[] costs) {
        if (n == 0) { return 0; }
        int []dp = new int[n+1];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        dp[1] = costs[0] + (int) Math.pow(1 - 0, 2);
        if (n == 1) {
            return dp[n];
        }
        if (n == 2) {
            dp[2] = costs[2 - 1] + Math.min(dp[0] + (int) Math.pow(2 - 0, 2), dp[1] + (int) Math.pow(2 - 1, 2));
            return dp[2];
        }
        dp[2] = costs[2 - 1] + Math.min(dp[0] + (int) Math.pow(2 - 0, 2), dp[1] + (int) Math.pow(2 - 1, 2));
        return process(costs, dp, n);
    }

    public static int process(int []costs, int []dp, int i) {
        if (i < dp.length) {
            if (dp[i] != -1) {
                return dp[i];
            }
            if (i >= 3) {
                int k = i;
                int i_1 = 1 + process(costs, dp, k - 1);
                k = i;
                int i_2 = 4 + process(costs, dp, k - 2);
                k = i;
                int i_3 = 9 + process(costs, dp, k - 3);
                dp[i] = costs[i - 1] + Math.min(i_1, Math.min(i_2, i_3));
            }
            return dp[i];
        }
        return Integer.MAX_VALUE;
    }

    public static String majorityFrequencyGroup(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        Map<Integer, Integer> freqMap = new HashMap<>();
        int max = 0, vmax = 0;
        for (int freq : map.values()) {
            int val = freqMap.getOrDefault(freq, 0) + 1;
            if (val > max || (val == max && freq > vmax)) {
                max = val;
                vmax = freq;
            }
            freqMap.put(freq, val);
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == vmax) {
                sb.append(entry.getKey());
            }
        }
        return sb.toString();
    }

}
