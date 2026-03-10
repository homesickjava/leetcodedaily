package august.race;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Race63 {

    public static void main(String[] args) {
        int tasks[] = new int[100000];
        for (int i = 0; i < 100000; i++) {
            tasks[i] = 1000000000;
        }
        System.out.println(taskSchedulerII(tasks, 100000));
    }

    public static long taskSchedulerII(int[] tasks, int space) {
        long count = 0;
        HashMap<Integer, Long> map = new HashMap<>();
        for (int task : tasks) {
            map.put(task, (count = Math.max(count, map.getOrDefault(task, 0L)) + 1) + space);
        }
        return count;
    }

    public static long taskSchedulerII2(int[] tasks, int space) {
        if (tasks == null || tasks.length == 0)
            return 0;
        int m = tasks.length;
        if (m == 1) {
            return 1;
        }
        if (m == 2 && tasks[0] == tasks[1]) {
            return space + 2;
        }
        if (m == 2 && tasks[0] != tasks[1]) {
            return 2;
        }
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < m; i++) {
            set.add(tasks[i]);
        }
        if (set.size() == tasks.length) {
            return tasks.length;
        }
        if (set.size() == 1) {
            if (space == 1) {
                return (long)(tasks.length * 2 - 1);
            }
            return (long)((long)tasks.length * (long)space);
        }
        Map<Integer, Long> map = new HashMap<>();
        long ans = process(tasks, -1, 0, space, map, 1l);
        return ans;
    }

    static long ans = 0l;
    public static long process(int[] tasks, int oldtask, int taskIdx, int space, Map<Integer, Long> map, long length) {
        if (taskIdx < tasks.length) {
            if (map.get(tasks[taskIdx]) != null && (long)(length - map.get(tasks[taskIdx])) < (long)(space + 1)) {
                length = map.get(tasks[taskIdx]) + space + 1l;
                ans = length;
            } else {
                ans = ans + 1;
            }
            map.put(tasks[taskIdx], length);
            ans = process(tasks, tasks[taskIdx], ++taskIdx, space, map, ++length);
        }
        return ans;
    }



}
