package lc2025.lc202501;

import java.util.*;

public class TaskManager {

    public static void main(String[] args) {

    }

    Map<Integer, List<int[]>> map;

    public TaskManager(List<List<Integer>> tasks) {
        map = new HashMap<>();
    }

    public void add(int userId, int taskId, int priority) {
        List<int[]> list = map.get(userId);
        if (list == null) list = new ArrayList<>();
        list.add(new int[]{taskId, priority});
        map.put(userId, list);
    }

    public void edit(int taskId, int newPriority) {
        Set<Integer> users = map.keySet();
        for (int u : users) {
            List<int[]> list = map.get(u);
            for (int i = 0; i < list.size(); i++) {
                int[] arr = list.get(i);
                if (arr[0] == taskId) {
                    arr[1] = newPriority;
                }
            }
        }
    }

    public void rmv(int taskId) {
        Set<Integer> users = map.keySet();
        for (int u : users) {
            List<int[]> list = map.get(u);
            for (int i = 0; i < list.size(); i++) {
                int[] arr = list.get(i);
                if (arr[0] == taskId) {
                    arr[0] = -1;
                }
            }
        }
    }

    public int execTop() {
        Set<Integer> users = map.keySet();
        for (int u : users) {
            List<int[]> tasks = map.get(u);

        }
        return 0;
    }

}
