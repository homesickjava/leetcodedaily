package dec.zuoshen.c202212MonW1;


import common.TreeNode;

public class Class2458 {

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1, new TreeNode(3, new TreeNode(2), null), new TreeNode(4, new TreeNode(6), new TreeNode(5, null, new TreeNode(7))));
        int queryes[] = new int[]{4};
        int[] ans = treeQueries(root, queryes);
        for (int k : ans)
            System.out.println(k);
    }

    public static final int MAXN = 100010;
    public static int[] dfn = new int[MAXN];
    public static int[] height = new int[MAXN];
    public static int[] size = new int[MAXN];
    public static int[] maxl = new int[MAXN];
    public static int[] maxr = new int[MAXN];
    public static int n;

    public static int[] treeQueries(TreeNode root, int[] queries) {
        n = 0;
        dfs(root, 0);
        for (int i = 1; i < n; i++) {
            maxl[i] = Math.max(maxl[i - 1], height[i]);
        }
        maxr[n + 1] = 0;
        for (int i = n; i >= 1; i--) {
            maxr[i] = Math.max(maxr[i + 1], height[i]);
        }
        int m = queries.length;
        int ans[] = new int[m];
        for (int i = 0; i < m; i++) {
            int leftMax = maxl[dfn[queries[i]] - 1];
            int rightMax = maxr[dfn[queries[i]] + size[dfn[queries[i]]]];
            ans[i] = Math.max(leftMax, rightMax);
        }
        return ans;
    }

    public static void dfs(TreeNode head, int h) {
        int i = ++n;
        dfn[head.val] = i;
        height[i] = h;
        size[i] = 1;
        if (head.left != null) {
            dfs(head.left, h + 1);
            size[i] += size[dfn[head.left.val]];
        }
        if (head.right != null) {
            dfs(head.right, h + 1);
            size[i] += size[dfn[head.right.val]];
        }
    }
}
