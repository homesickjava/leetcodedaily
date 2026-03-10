
package lc2025.lc202503;

import java.util.*;

public class HSBC2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 读取输入
        int numSatellite = scanner.nextInt();
        int constX = scanner.nextInt(); // constX 始终为 2

        // 构建邻接表
        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < numSatellite; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        // 读取卫星连接关系
        for (int i = 0; i < numSatellite - 1; i++) {
            int from = scanner.nextInt();
            int to = scanner.nextInt();
            adjacencyList.get(from).add(to);
            adjacencyList.get(to).add(from);
        }

        // 读取最大连接数
        int maxSatellites = scanner.nextInt();
        scanner.close();

        // 计算最小迭代次数
        int result = findMinIterations(numSatellite, adjacencyList, maxSatellites);
        System.out.println(result);
    }

    private static int findMinIterations(int numSatellite, List<List<Integer>> adjacencyList, int maxSatellites) {
        int[] distance = new int[numSatellite]; // 记录每个卫星到主卫星的距离
        Arrays.fill(distance, -1);
        distance[0] = 0; // 主卫星的距离为 0

        Queue<Integer> queue = new LinkedList<>();
        queue.add(0); // 从主卫星开始 BFS

        // BFS 遍历
        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int neighbor : adjacencyList.get(current)) {
                if (distance[neighbor] == -1) { // 如果卫星未被访问过
                    distance[neighbor] = distance[current] + 1; // 更新距离
                    queue.add(neighbor); // 加入队列
                }
            }
        }

        // 找到最大距离
        int maxDistance = 0;
        for (int d : distance) {
            if (d > maxDistance) {
                maxDistance = d;
            }
        }

        // 计算最小迭代次数
        return (int) Math.ceil((double) maxDistance / maxSatellites);
    }
}