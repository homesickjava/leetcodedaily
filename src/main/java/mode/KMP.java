package mode;

public class KMP {



    public static int isContains(int[]nums, int[] group) {
        if (nums == null || nums.length == 0 || group == null || group.length == 0) {
            return -1;
        }
        int x = 0;
        int y = 0;
        int next[] = getNext(group);
        while (x < nums.length && y < group.length) {
            if (nums[x] == group[y]) {
                x++;
                y++;
            } else if (next[y] == -1) {
                x++;
            } else {
                y = next[y];
            }
        }
        return y == group.length ? x - y : -1;
    }

    public static int[] getNext(int[] group) {
        if (group.length == 1) {
            return new int[]{-1};
        }
        int next[] =  new int[group.length];
        next[0] = -1;
        next[1] = 0;
        int i = 2;
        int cn = 0;
        while (i < group.length) {
            if (group[i - 1] == group[cn]) {
                next[i++] = ++cn;
            } else if (cn > 0) {
                cn = next[cn];
            } else {
                next[i++] = 0;
            }
        }
        return next;
    }


}
