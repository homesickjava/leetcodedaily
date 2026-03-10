package nov;


import java.util.*;

public class Class864 {

    public static void main(String[] args) {
        String []grid = new String[]{"b","A","a","@","B"};//{"@.a.#","###.#","b.A.B"};
        System.out.println(shortestPathAllKeys(grid));
    }

    public static int shortestPathAllKeys(String[] grid) {
        int N = grid.length;
        int M = grid[0].length();
        Deque<int[]> queue = new LinkedList<>();
        int x = 0, y = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i].charAt(j) == '@') {
                    x = i;
                    y = j;
                } else if (Character.isLowerCase(grid[i].charAt(j))) {
                    int size = map.size();
                    map.put(grid[i].charAt(j), size);
                }
            }
        }
        //在x, y, 钥匙状态下的，最小步数
        int [][][]steps = new int[N][M][1 << map.size()];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                Arrays.fill(steps[i][j], -1); //Arrays.fill只能用于一维数组
            }
        }
        queue.addFirst(new int[]{x,y,0});
        steps[x][y][0] = 0; //起始点步数为0
        int dir[][] = new int[][]{{0,1}, {0,-1}, {1,0}, {-1,0}};
        while (!queue.isEmpty()) {
            int []p = queue.pollLast();
            for (int[] arr : dir) {
                int nx = p[0] + arr[0];
                int ny = p[1] + arr[1];
                int state = p[2];
                //超出边界
                if (nx < 0 || nx >= grid.length || ny < 0 || ny >= grid[0].length()) {
                    continue;
                }
                int c = grid[nx].charAt(ny);
                //如果是墙
                if (c == '#') {
                    continue;
                }
                //如果是钥匙
                if (Character.isLowerCase(c)) {
                    int oldstate = state;
                    state |= 1 << (map.get((char)c)); //新的state
                    if (steps[nx][ny][state] == -1) { //新的状态下，该路径没有走过
                        queue.addFirst(new int[]{nx, ny, state});
                        steps[nx][ny][state] = steps[p[0]][p[1]][oldstate] + 1; //从旧的位置到新的位置多走了一步
                        if (state == (1 << map.size()) - 1) { //如果拿到了所有的钥匙
                            return steps[nx][ny][state];
                        }
                    }
                }
                //如果不是墙，或者是锁，且有相应的钥匙
                else if (c == '.' || c == '@' ||
                        (Character.isUpperCase(c) && ((state & (1 << map.get((char)Character.toLowerCase(c)))) != 0))) {
                    if (steps[nx][ny][state] == -1) {
                        queue.addFirst(new int[]{nx, ny, state});
                        steps[nx][ny][state] = steps[p[0]][p[1]][state] + 1;
                    }
                }
            }
        }
        return -1;
    }

    public static int shortestPathAllKeys3(String[] grid) {
        int N = grid.length;
        int M = grid[0].length();
        Queue<int[]> queue = new LinkedList<>();
        int dir[][] = new int[][]{{0,1}, {0,-1}, {1,0}, {-1,0}};
        int totalkeys = 0;
        int x = 0, y = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i].charAt(j) == '@') {
                    x = i; y = j;
                }
                if (Character.isLowerCase(grid[i].charAt(j))) {
                    ++totalkeys;
                }
            }
        }
        boolean visit[][][] = new boolean[N][M][1 << totalkeys];
        // x,y：坐标
        // key : 表示所有钥匙的一个整数
        // steps : 目前为止一共走了几步
        // totalkeys : 总共有多少个钥匙
        queue.add(new int[]{x, y, 0});
        visit[x][y][0] = true;
        int min = 0;
        while (!queue.isEmpty()) {
            int []point = queue.poll();
            for (int i = 0; i < dir.length; i++) {
                int newx = point[0] + dir[i][0];
                int newy = point[1] + dir[i][1];
                //超出边界
                if (newx < 0 || newx >= grid.length || newy < 0 || newy >= grid[0].length()) {
                    continue;
                }
                char c = grid[newx].charAt(newy);
                int state = point[2];
                //如果是墙，直接跳过
                if (c == '#') {
                    continue;
                }
                //拿到钥匙
                if (Character.isLowerCase(c)) {
                    state |= 1 << (c - 'a');
                    queue.add(new int[]{newx, newy, state});
                    visit[newx][newy][state] = true;
                }
                //如果走过了这个路径，就直接跳过
                if (visit[newx][newy][1 >> (c - 'a')]) {
                    continue;
                }
                //如果钥匙已经都拿完了，退出
                if (state == 1 << totalkeys - 1) {
                    return min;
                }
                //如果下一个方向不是墙
                //或者下一个方向上是锁，但是又有了钥匙的话，就可以继续走
                if (grid[newx].charAt(newy) == '.' ||
                        (Character.isUpperCase(c) &&
                                     ((state >> (c - 'A')) & 1) == 1)) {
                    if (!visit[newx][newy][state]) { //如果之前没访问过
                        queue.add(new int[]{newx, newy, state});
                        visit[newx][newy][state] = true;
                    }
                }
            }
            min++;
        }
        return min;
    }

    static class Points {
        int x;
        int y;
        int tabs[];
        int steps;
        int totalkeys;

        public Points(int x, int y, int tabs[], int steps, int totalkeys) {
            this.x = x;
            this.y = y;
            this.tabs = tabs;
            this.steps = steps;
            this.totalkeys = totalkeys;
        }
    }

    public static int shortestPathAllKeys2(String[] grid) {
        int N = grid.length;
        int M = grid[0].length();
        int dp[][] = new int[N][M];
        Set<Character> set = new HashSet<>();
        int x = 0, y = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i].charAt(j) >= 'a' && grid[i].charAt(j) <= 'z') {
                    set.add(grid[i].charAt(j));
                }
                if (grid[i].charAt(j) == '@') {
                    x = i;
                    y = j;
                }
                dp[i][j] =
                        grid[i].charAt(j) == '#' //是墙的话，值为-1
                        ? -1
                        : grid[i].charAt(j) >= 'a' && grid[i].charAt(j) <= 'z' //是钥匙的话，值为 1
                                ? 1
                                : grid[i].charAt(j) >= 'A' && grid[i].charAt(j) <= 'Z' //是锁的话，值为 -2
                                        ? -2
                                        : 0;  //不是墙、也不是钥匙、也不是锁，那么值为0
            }
        }
        Set<Character> keysSet = new HashSet<>();
        boolean [][]goes = new boolean[N][M];
        int ans = process(x + 1, y, set.size(), keysSet, grid, goes);
        ans = Math.min(ans, process(x, y + 1, set.size(), keysSet, grid, goes));
        return ans;
    }

    public static int process(int i, int j, int goal, Set<Character> keysSet, String[] grid, boolean[][] goes) {
        goes[i][j] = true;
        if (grid[i].charAt(j) >= 'a' && grid[i].charAt(j) <= 'z') {
            keysSet.add(grid[i].charAt(j));
        }
        if (keysSet.size() == goal) {
            return 1;
        }
        if (grid[i].charAt(j) >= 'A' && grid[i].charAt(j) <= 'Z') {
            if (!keysSet.contains((char)(grid[i].charAt(j) + 32))) {
                return 100000;
            }
        }
        if (grid[i].charAt(j) == '#') {
            return 100000;
        }
        int ans = Integer.MAX_VALUE, down = 0, right = 0, up = 0, left = 0;
        if (i + 1 < grid.length && j < grid[0].length() && !goes[i + 1][j])
            down += 1 + process(i + 1, j, goal, keysSet, grid, goes);
        ans = Math.min(ans, down);
        if (i < grid.length && j + 1< grid[0].length() && !goes[i][j + 1])
            right += 1 + process(i, j + 1, goal, keysSet, grid, goes);
        ans = Math.min(ans, right);
        if (i >= 1 && i < grid.length - 1 && j < grid[0].length() && !goes[i - 1][j])
            up += 1 + process(i - 1, j, goal, keysSet, grid, goes);
        ans = Math.min(ans, up);
        if (i < grid.length - 1 && j >= 1 && j < grid[0].length() && !goes[i][j - 1])
            left += 1 + process(i, j - 1, goal, keysSet, grid, goes);
        ans = Math.min(ans, left);
        return ans;
    }
}
