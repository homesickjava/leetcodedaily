package july.daily;

import java.util.*;

public class Class757 {

    public static void main(String[] args) {
//        int [][]intervals = new int[][]{{0,3},{0,4},{0,9},{8,9},{0,7},{1,4},{6,10},{0,4},{3,7},{6,8}};
        int [][]intervals = new int[][]{{11,24},{12,25},{2,8},{14,25},{10,23}};
//        int [][]intervals = new int[][]{{2,10},{3,7},{3,15},{4,11},{6,12},{6,16},{7,8},{7,11},{7,15},{11,12}};
//        int [][]intervals = new int[][]{{33,44},{42,43},{13,37},{24,33},{24,33},{25,48},{10,47},{18,24},{29,37},{7,34}};
        System.out.println(intersectionSizeTwo(intervals));
    }

    public static int intersectionSizeTwo2(int[][] intervals) {
        Program prom[] = new Program[intervals.length];
        for (int i = 0; i < intervals.length; i++) {
            prom[i] = new Program(intervals[i][0], intervals[i][1]);
        }
        Arrays.sort(prom, new ProgramComparetor());
        Set<Integer> set = new HashSet<>();
        int end = prom[0].end;
        int start = end - 1;
        set.add(start);
        set.add(end);
        for (int i = 1; i < prom.length; i++) {
            if (prom[i].start <= start) {
                if (prom[i].end >= end) {
                    continue;
                }
            } else {
                if (prom[i].start <= end) {
                    set.add(prom[i].end);
                    start = end;
                    end = prom[i].end;
                    continue;
                }
                end = prom[i].end;
                start = end - 1;
            }
            set.add(start);
            set.add(end);
        }
        int k = set.size();
        return k;
    }

    public static int intersectionSizeTwo(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] != b[1] ? a[1] - b[1] : b[0] - a[0]);
        int n = intervals.length;
        int end = intervals[0][1];
        int start = end - 1;
        int ans = 2;
        for (int i = 1; i < n; i++) {
            if (intervals[i][0] > start) {
                if (intervals[i][0] <= end) {
                    ans += 1;
                    start = end;
                } else {
                    ans += 2;
                    start = intervals[i][1] - 1;
                }
                end = intervals[i][1];
            }
        }
        return ans;
    }
}

class Program {
    int start;
    int end;
    public Program(int start, int end) {
        this.start = start;
        this.end = end;
    }
}

class ProgramComparetor implements  Comparator<Program> {
    @Override
    public int compare(Program o1, Program o2) {
        return o1.end != o2.end ? o1.end - o2.end : o2.start - o1.start;
    }
}