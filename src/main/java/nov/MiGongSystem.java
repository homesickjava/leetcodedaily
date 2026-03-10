package nov;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class MiGongSystem {

    public static void main(String[] args) {
        System.out.println("dldlr".compareTo("dldr"));
        int [][]maze = new int[][]{{0,1,0,0,1,0,0,1,0,0},{0,0,1,0,0,1,0,0,1,0},{0,0,0,0,0,0,1,0,0,1},{0,0,0,0,0,0,1,0,0,1},{0,1,0,0,1,0,0,1,0,0},{0,0,1,0,0,1,0,0,0,0},{0,0,0,0,0,0,1,0,0,0},{1,0,0,1,0,0,0,0,0,1},{0,1,0,0,1,0,0,1,0,0},{0,0,0,0,0,1,0,0,1,0}};
        int []start = new int[]{2,4};
        int []dest = new int[]{7,6};
        System.out.println(findShortestWay(maze, start, dest));
    }

    /**
     * 迷宫I
     * 490题
     */
    public static boolean hasPath(int[][] maze, int[] start, int[] destination) {
        int N = maze.length;
        int M = maze[0].length;
        boolean [][]visit = new boolean[N][M];
        Queue<int[]> queue = new LinkedList<>();
        queue.add(start);
        visit[start[0]][start[1]] = true;
        int direct[][] = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        while (!queue.isEmpty()) {
            int cur[] = queue.poll();
            if (cur[0] >= 0 && cur[1] >= 0 && cur[0] < N && cur[1] < M) {
                if (cur[0] == destination[0] && cur[1] == destination[1]) {
                    return true;
                }
                visit[cur[0]][cur[1]] = true;
                for (int k = 0; k < direct.length; k++) {
                    int arr[] = direct[k];
                    int i = cur[0] + arr[0];
                    int j = cur[1] + arr[1];
                    while (i >= 0 && i < N && j >= 0 && j < M && maze[i][j] == 0) {
                        i = i + arr[0];
                        j = j + arr[1];
                    }
                    if (!visit[i - arr[0]][j - arr[1]]) {
                        queue.add(new int[]{i - arr[0], j - arr[1]});
                    }
                }
            }
        }
        return false;
    }


    /**
     * 迷宫II
     * 505题
     */
    public static int shortestDistance(int[][] maze, int[] ball, int[] hole) {
        int N = maze.length;
        int M = maze[0].length;
        int [][]visit = new int[N][M]; //记录{i, j}路径下的步数，同时记录这个位置是否曾经走过
        for (int i = 0; i < N; i++) {
            Arrays.fill(visit[i], -1);
        }
        visit[ball[0]][ball[1]] = 0;
        Queue<int[]> queue = new LinkedList<>(); //用于BFS
        queue.add(ball);
        int direct[][] = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        while (!queue.isEmpty()) {
            int start[] = queue.poll();
            //边界判断
            if (start[0] >= 0 && start[1] >= 0 && start[0] < N && start[1] < M) {
                for (int k = 0; k < direct.length; k++) {
                    int arr[] = direct[k];
                    int i = start[0] + arr[0];
                    int j = start[1] + arr[1];
                    while (i >= 0 && i < N && j >= 0 && j < M && maze[i][j] == 0) {
                        i = i + arr[0];
                        j = j + arr[1];
                    }
                    int nx = i - arr[0];
                    int ny = j - arr[1];
                    //用旧的ball位置计算新的visit的步数
                    int nstep = visit[start[0]][start[1]] + Math.abs(nx - start[0]) + Math.abs(ny - start[1]);
                    //没走过，或者之前走过的步数大于当前的步数，则更新
                    if (visit[nx][ny] == -1 || nstep < visit[nx][ny]) {
                        visit[nx][ny] = nstep; //统计该位置下新的步数
                        queue.add(new int[]{nx, ny}); //把新位置加到队列中
                    }
                }
            }
        }
        return visit[hole[0]][hole[1]];
    }


    /**
     * 迷宫III
     * 499题
     */
    public static String findShortestWay(int[][] maze, int[] ball, int[] hole) {
        int N = maze.length;
        int M = maze[0].length;
        int [][]visit = new int[N][M]; //记录{i, j}路径下的步数，同时记录这个位置是否曾经走过
        String [][]steps = new String[N][M];
        for (int i = 0; i < N; i++) {
            Arrays.fill(visit[i], -1);
            Arrays.fill(steps[i], "");
        }
        visit[ball[0]][ball[1]] = 0;
        Queue<int[]> queue = new LinkedList<>(); //用于BFS
        queue.add(ball);
        int direct[][] = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        while (!queue.isEmpty()) {
            int start[] = queue.poll();
            //边界判断
            if (start[0] >= 0 && start[1] >= 0 && start[0] < N && start[1] < M) {
                for (int k = 0; k < direct.length; k++) {
                    String dir = null;
                    switch (k) {
                        case 0:
                            dir = "r";
                            break;
                        case 1:
                            dir = "l";
                            break;
                        case 2:
                            dir = "d";
                            break;
                        case 3:
                            dir = "u";
                            break;
                    }
                    int arr[] = direct[k];
                    int i = start[0] + arr[0];
                    int j = start[1] + arr[1];
                    while (i >= 0 && i < N && j >= 0 && j < M && maze[i][j] == 0) {
                        if (i == hole[0] && j == hole[1]) {
                            int nsteps = visit[start[0]][start[1]] + Math.abs(i - start[0]) + Math.abs(j - start[1]);
                            if (visit[i][j] == -1 || visit[i][j] > nsteps) {
                                visit[i][j] = nsteps;
                                steps[hole[0]][hole[1]] = steps[start[0]][start[1]] + dir;
                            } else if (visit[i][j] == nsteps) {
                                String nstep = steps[start[0]][start[1]] + dir;
                                String ostep = steps[hole[0]][hole[1]];
                                if (nstep.compareTo(ostep) < 0) {
                                    steps[hole[0]][hole[1]] = nstep;
                                }
                            }
                        }
                        i = i + arr[0];
                        j = j + arr[1];
                    }
                    int nx = i - arr[0];
                    int ny = j - arr[1];
                    //用旧的ball位置计算新的visit的步数
                    int nvisit = visit[start[0]][start[1]] + Math.abs(nx - start[0]) + Math.abs(ny - start[1]);
                    String nstep = steps[start[0]][start[1]] + dir;
                    //没走过，或者之前走过的步数大于当前的步数，则更新
                    if (visit[nx][ny] == -1 || nvisit < visit[nx][ny] || (nvisit == visit[nx][ny] && (nstep.compareTo(steps[nx][ny]) < 0))) {
                        visit[nx][ny] = nvisit; //统计该位置下新的步数
                        queue.add(new int[]{nx, ny}); //把新位置加到队列中
                        steps[nx][ny] = nstep; //更新该位置的路径值
                    }
                }
            }
        }
        return steps[hole[0]][hole[1]] == "" ? "impossible" : steps[hole[0]][hole[1]];
    }

}
