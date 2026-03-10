package dec.daily;


public class Class1764 {

    public static void main(String[] args) {
        int[][] groups = new int[][]{{-27},{-40}};
        int[] nums = new int[]{10,18,41,-13,25,48,-40,40,-34,-13,17,43,32,-28,28,-19,-47,45,3,42,-2,33, 28,-9,-11,-16,3,34,-30,-6,32,23,24,-14,-14,1,40,-43,-34,40,23,9,14,14,-31, 50,-18,-23,-19,-21,38,24,-41,-28,47,-8,17,-34,-45,-24,7,-5,7,-23,-42,-4,31, 48,40,15,-27,-39,50,-40,38,-18,26,17,49,-18,28,9,3,42,5,-43,9,-36,15,38, -15,-33,-21,4,-11,24,-15};
        System.out.println(canChoose(groups, nums));
    }


    public static boolean canChoose(int[][] groups, int[] nums) {
        int res = -1;
        for (int i = 0; i < groups.length; i++) {
            int ans = isContains(nums, res + 1, groups[i]);
            if (ans == -1 || ans <= res) return false;
            res = ans + groups[i].length - 1;
        }
        return true;
    }

    public static int isContains(int[]nums, int numsIdx, int[] group) {
        if (nums == null || nums.length == 0 || group == null || group.length == 0) {
            return -1;
        }
        int x = numsIdx;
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
