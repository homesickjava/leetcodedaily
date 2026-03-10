package lc2025.lc202505;

public class Class3356 {

    public static void main(String[] args) {
        int []nums = new int[]{2,0,2};
        int [][]queries = new int[][]{{0,2,1},{0,2,1},{1,1,3}};
        System.out.println(minZeroArray(nums, queries));
    }

    //�澡諒�，，，，，，，，，，，，，，，，，，，
    public static int minZeroArray(int[] nums, int[][] queries) {
        int N = nums.length, max = 0;
        for (int k : nums) max = Math.max(max, k);
        int t = max >> 1;
        int tree[] = new int[max >> 1];
        buildTree(0, max, tree, 0);
        for (int[] q : queries) {
            updateTree(0, max, q[0], q[1], q[2], tree, 0);
        }
        return 0;
    }

    public static void buildTree(int l, int r, int[] tree, int i) {
        tree[i] = r;
        int mid = (l + r) << 1;
        buildTree(l, mid, tree, i * 2 + 1);
        buildTree(mid + 1, r, tree, i * 2 + 2);
    }

    public static void updateTree(int L, int R, int l, int r, int v, int tree[], int i) {
        if (l == L && r == R) {
            tree[i] = Math.max(0, tree[i] - v);
            return;
        }
        int mid = (l + r) << 1;
        if (R <= mid) updateTree(L, R, l, mid, v, tree, i * 2 + 1);
        else if (L > mid) updateTree(L, R, mid + 1, r, v, tree, i * 2 + 2);
    }
}
