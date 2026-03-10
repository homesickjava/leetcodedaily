package june.segtree;

import java.util.*;

public class ClassLCP52 {

    public static void main(String[] args) {
        ClassLCP52 obj = new ClassLCP52();

        LCP52TreeNode root6964963 = new LCP52TreeNode(6964963);
        LCP52TreeNode root13587021 = new LCP52TreeNode(13587021);
        LCP52TreeNode root29840687 = new LCP52TreeNode(29840687);
        LCP52TreeNode root37689877 = new LCP52TreeNode(37689877);
        LCP52TreeNode root105339101 = new LCP52TreeNode(105339101);
        LCP52TreeNode root107982306 = new LCP52TreeNode(107982306);
        LCP52TreeNode root148623455 = new LCP52TreeNode(148623455);
        LCP52TreeNode root209432040 = new LCP52TreeNode(209432040);
        LCP52TreeNode root250413657 = new LCP52TreeNode(250413657);
        LCP52TreeNode root269256039 = new LCP52TreeNode(269256039);
        LCP52TreeNode root270290839 = new LCP52TreeNode(270290839);
        LCP52TreeNode root280079681 = new LCP52TreeNode(280079681);
        LCP52TreeNode root413268349 = new LCP52TreeNode(413268349);
        LCP52TreeNode root424368851 = new LCP52TreeNode(424368851);
        LCP52TreeNode root429501903 = new LCP52TreeNode(429501903);
        LCP52TreeNode root441506151 = new LCP52TreeNode(441506151);
        LCP52TreeNode root516078990 = new LCP52TreeNode(516078990);
        LCP52TreeNode root524288837 = new LCP52TreeNode(524288837);
        LCP52TreeNode root524642636 = new LCP52TreeNode(524642636);
        LCP52TreeNode root539680733 = new LCP52TreeNode(539680733);
        LCP52TreeNode root544276269 = new LCP52TreeNode(544276269);
        LCP52TreeNode root561214522 = new LCP52TreeNode(561214522);
        LCP52TreeNode root590939353 = new LCP52TreeNode(590939353);
        LCP52TreeNode root611196257 = new LCP52TreeNode(611196257);
        LCP52TreeNode root651178437 = new LCP52TreeNode(651178437);
        LCP52TreeNode root681069192 = new LCP52TreeNode(681069192);
        LCP52TreeNode root720794348 = new LCP52TreeNode(720794348);
        LCP52TreeNode root729236596 = new LCP52TreeNode(729236596);
        LCP52TreeNode root740472136 = new LCP52TreeNode(740472136);
        LCP52TreeNode root805488596 = new LCP52TreeNode(805488596);
        LCP52TreeNode root850240349 = new LCP52TreeNode(850240349);
        LCP52TreeNode root863543035 = new LCP52TreeNode(863543035);
        LCP52TreeNode root901221462 = new LCP52TreeNode(901221462);
        LCP52TreeNode root902397326 = new LCP52TreeNode(902397326);
        LCP52TreeNode root916885455 = new LCP52TreeNode(916885455);
        LCP52TreeNode root941286922 = new LCP52TreeNode(941286922);
        LCP52TreeNode root942196700 = new LCP52TreeNode(942196700);
        LCP52TreeNode root969014132 = new LCP52TreeNode(969014132);
        LCP52TreeNode root971858968 = new LCP52TreeNode(971858968);
        LCP52TreeNode root987531210 = new LCP52TreeNode(987531210);
        root524642636.left = root269256039;
        root524642636.right = root740472136;

        root269256039.left = root250413657;
        root269256039.right = root413268349;
        root740472136.left = root729236596;
        root740472136.right = root942196700;

        root250413657.left = root29840687;
        root413268349.left = root280079681;
        root413268349.right = root429501903;
        root729236596.left = root611196257;
        root942196700.left = root863543035;
        root942196700.right = root971858968;


        root29840687.left = root13587021;
        root29840687.right = root148623455;
        root280079681.left = root270290839;
        root429501903.left = root424368851;
        root429501903.right = root516078990;
        root611196257.left = root561214522;
        root611196257.right = root681069192;
        root863543035.left = root850240349;
        root863543035.right = root916885455;
        root971858968.left = root969014132;
        root971858968.right = root987531210;


        root13587021.left = root6964963;
        root148623455.left = root37689877;
        root148623455.right = root209432040;
        root516078990.left = root441506151;
        root516078990.right = root524288837;
        root561214522.left = root544276269;
        root561214522.right = root590939353;
        root681069192.left = root651178437;
        root681069192.right = root720794348;
        root850240349.left = root805488596;
        root916885455.left = root902397326;
        root916885455.right = root941286922;

        root37689877.right = root105339101;
        root544276269.left = root539680733;
        root902397326.left = root901221462;

        root105339101.right = root107982306;

        int opt[][] = new int[][]{{1,441506151,916885455},{0,269256039,902397326},{0,720794348,863543035},{1,539680733,971858968},{1,107982306,611196257},{0,516078990,524642636},{1,942196700,987531210},{1,37689877,516078990},{1,29840687,441506151},{1,280079681,941286922},{0,13587021,590939353},{0,37689877,901221462},{0,720794348,902397326},{0,424368851,524288837},{0,441506151,863543035},{0,6964963,441506151},{1,429501903,681069192},{1,413268349,729236596},{1,681069192,969014132},{0,107982306,269256039},{0,524288837,863543035},{1,413268349,429501903},{1,107982306,424368851},{0,107982306,720794348},{1,269256039,805488596},{0,13587021,916885455},{1,6964963,270290839},{1,590939353,611196257},{0,269256039,729236596},{0,413268349,969014132},{0,424368851,681069192},{1,13587021,971858968},{1,29840687,413268349},{0,516078990,740472136},{1,561214522,681069192},{0,37689877,729236596},{0,250413657,539680733},{0,740472136,969014132},{0,269256039,902397326},{0,651178437,805488596},{0,105339101,544276269},{0,6964963,209432040},{0,429501903,720794348},{0,280079681,413268349},{0,729236596,902397326},{0,429501903,544276269},{1,148623455,539680733}};
        System.out.println(obj.getNumber(root524642636, opt));












/*
        LCP52TreeNode root23 = new LCP52TreeNode(23);
        LCP52TreeNode root4 = new LCP52TreeNode(4);
        LCP52TreeNode root47 = new LCP52TreeNode(47);
        LCP52TreeNode root2 = new LCP52TreeNode(2);
        LCP52TreeNode root21 = new LCP52TreeNode(21);
        LCP52TreeNode root35 = new LCP52TreeNode(35);
        LCP52TreeNode root94 = new LCP52TreeNode(94);
        LCP52TreeNode root0 = new LCP52TreeNode(0);
        LCP52TreeNode root14 = new LCP52TreeNode(14);
        LCP52TreeNode root22 = new LCP52TreeNode(22);
        LCP52TreeNode root28 = new LCP52TreeNode(28);
        LCP52TreeNode root36 = new LCP52TreeNode(36);
        LCP52TreeNode root51 = new LCP52TreeNode(51);
        LCP52TreeNode root100 = new LCP52TreeNode(100);
        LCP52TreeNode root40 = new LCP52TreeNode(40);
        LCP52TreeNode root49 = new LCP52TreeNode(49);
        LCP52TreeNode root54 = new LCP52TreeNode(54);
        LCP52TreeNode root83 = new LCP52TreeNode(83);
        LCP52TreeNode root66 = new LCP52TreeNode(66);
        LCP52TreeNode root85 = new LCP52TreeNode(85);
        root23.left = root4;
        root23.right = root47;
        root4.left = root2;
        root4.right = root21;
        root47.left = root35;
        root47.right = root94;
        root2.left = root0;
        root21.left = root14;
        root21.right = root22;
        root35.left = root28;
        root35.right = root36;
        root94.left = root51;
        root94.right = root100;
        root36.right = root40;
        root51.left = root49;
        root51.right = root54;
        root54.right = root83;
        root83.left = root66;
        root83.right = root85;
        int opt[][] = new int[][]{{1,0,51},{0,2,36},{0,2,54},{1,35,66}};
*/
/*
        LCP52TreeNode root71 = new LCP52TreeNode(71);
        LCP52TreeNode root64 = new LCP52TreeNode(64);
        LCP52TreeNode root7 = new LCP52TreeNode(7);
        LCP52TreeNode root66 = new LCP52TreeNode(66);
        LCP52TreeNode root59 = new LCP52TreeNode(59);
        LCP52TreeNode root27 = new LCP52TreeNode(27);
        LCP52TreeNode root31 = new LCP52TreeNode(31);
        root71.left = root64;
        root64.left = root7;
        root64.right = root66;
        root7.right = root59;
        root59.left = root27;
        root27.right = root31;
        int opt[][] = new int[][]{{1,27,31},{0,59,59},{0,64,64}};
*/
/*
        LCP52TreeNode root1 = new LCP52TreeNode(1);
        LCP52TreeNode root2 = new LCP52TreeNode(2);
        LCP52TreeNode root3 = new LCP52TreeNode(3);
        LCP52TreeNode root4 = new LCP52TreeNode(4);
        LCP52TreeNode root5 = new LCP52TreeNode(5);
        root1.right = root2;
        root2.right = root3;
        root3.right = root4;
        root4.right = root5;
        int opt[][] = new int[][]{{1,2,4},{1,1,3},{0,3,5}};
*/
        System.out.println(obj.getNumber(root524642636, opt));
    }

    public int getNumber(LCP52TreeNode root, int[][] ops) {
        Map<Integer, Integer> map = getNodeVal(root);
        int N = map.size();
        LCP52SegTree tree = new LCP52SegTree(1, N);
        for (int i = 0; i < ops.length; i++) {
            tree.update(map.get(ops[i][1]), map.get(ops[i][2]),1, N, 1, ops[i][0]);
        }
        return tree.query(1, N, 1, N, 1);
    }
    private Map<Integer, Integer> getNodeVal(LCP52TreeNode root) {
        Queue<LCP52TreeNode> queue = new LinkedList<>();
        queue.add(root);
        Set<Integer> set = new TreeSet<>();
        while (!queue.isEmpty()) {
            LCP52TreeNode node = queue.poll();
            if (node != null) {
                set.add(node.val);
                queue.add(node.left);
                queue.add(node.right);
            }
        }
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;
        for (int i : set) {
            map.put(i, ++count);
        }
        return map;
    }

}

class LCP52TreeNode {
    int val;
    LCP52TreeNode left;
    LCP52TreeNode right;
    LCP52TreeNode(int x) { val = x; }
}

class LCP52SegTree {

    int []arr;
    int []len;
    int []red;
    int []blue;
    boolean []update;

    public LCP52SegTree(int l, int r) {
        int N = (r - l + 1);
        arr = new int[N << 2];
        len = new int[N << 2];
        red = new int[N << 2];
        blue = new int[N << 2];
        update = new boolean[N << 2];
        build(1, N, 1);
    }

    public void build(int l, int r, int rt) {
        if (l == r) {
            arr[rt] = l;
            len[rt] = 1;
            return;
        }
        int mid = (l + r) >> 1;
        build(l, mid, rt<<1);
        build(mid+1, r, rt<<1|1);
        pushUp(rt, 0);
    }

    public void pushUp(int rt, int type) {
        if (type == 1) {
            red[rt] = Math.min(len[rt], red[rt<<1] + red[rt<<1|1]);
            blue[rt] = Math.max(0, len[rt] - red[rt]);
        } else {
            if (((blue[rt<<1] !=0 || red[rt<<1]==0)&& blue[rt<<1|1]==0 && red[rt<<1|1]==0) ||
                    ((blue[rt<<1|1] !=0 || red[rt<<1|1]==0)&& blue[rt<<1]==0 && red[rt<<1]==0)){
                red[rt] = Math.min(len[rt], red[rt<<1] + red[rt<<1|1]);
                blue[rt] = Math.max(0, len[rt] - red[rt]);
            } else {
                blue[rt] = Math.min(len[rt], blue[rt<<1] + blue[rt<<1|1]);
                red[rt] = Math.max(0, len[rt] - blue[rt]);
            }
        }
        len[rt] = len[rt<<1] + len[rt<<1|1];
    }

    public void pushDown2(int rt, int type) {
        if (update[rt] && rt<<1 < len.length) {
            if (type == 0) {
                blue[rt << 1] = Math.min(blue[rt], len[rt<<1]);
                blue[rt << 1 | 1] = Math.min(blue[rt], len[rt<<1|1]);
                red[rt << 1] = Math.min(red[rt], len[rt<<1]);
                red[rt << 1 | 1] = Math.min(red[rt], len[rt<<1|1]);
            } else {
                red[rt << 1] = Math.min(red[rt], len[rt<<1]);
                red[rt << 1 | 1] = Math.min(red[rt], len[rt<<1|1]);
                blue[rt << 1] = Math.min(blue[rt], len[rt<<1]);
                blue[rt << 1 | 1] = Math.min(blue[rt], len[rt<<1|1]);
            }
            update[rt<<1] = true;
            update[rt<<1|1] = true;
            update[rt] = false;
        }
    }

    public void pushDown(int rt, int type) {
        if (update[rt] && rt<<1 < len.length) {
            Queue<Integer> queue = new LinkedList<>();
            queue.add(rt);
            while (!queue.isEmpty()) {
                rt = queue.poll();
                if (rt << 1 < len.length) {
                    if (type == 0) {
                        blue[rt << 1] = Math.min(blue[rt], len[rt<<1]);
                        blue[rt << 1 | 1] = Math.min(blue[rt], len[rt<<1|1]);
                        red[rt << 1] = Math.min(red[rt], len[rt<<1]);
                        red[rt << 1 | 1] = Math.min(red[rt], len[rt<<1|1]);
                    } else {
                        red[rt << 1] = Math.min(red[rt], len[rt<<1]);
                        red[rt << 1 | 1] = Math.min(red[rt], len[rt<<1|1]);
                        blue[rt << 1] = Math.min(blue[rt], len[rt<<1]);
                        blue[rt << 1 | 1] = Math.min(blue[rt], len[rt<<1|1]);
                    }
                    queue.add(rt<<1);
                    queue.add(rt<<1|1);
                    update[rt] = false;
                }
            }
        }
    }

    public void update(int L, int R, int l, int r, int rt, int type) {
        if(L <= l && r <= R) {
            update[rt] = true;
            int change = r - l + 1;
            if (type==1) {
                red[rt] = Math.min(len[rt], red[rt]+change);
                blue[rt] = Math.max(0, len[rt] - red[rt]);
            } else {
                blue[rt] = Math.min(len[rt], blue[rt] + change);
                red[rt] = Math.max(0, len[rt] - blue[rt]);
            }
//            pushDown2(rt, type);
            return;
        }
        pushDown2(rt, type);
        int mid = (l + r) >> 1;
        if (L <= mid)
            update(L, R, l, mid, rt<<1, type);
        if (R > mid)
            update(L, R, mid+1, r, rt<<1|1, type);
        pushUp(rt, type);
    }

    public int query(int L, int R, int l, int r, int rt) {
        if(L <= l && r <= R) {
            return red[rt];
        }
        pushDown(rt, 1);
        int mid = (l + r) >> 1;
        int ans = 0;
        if (L <= mid)
            ans += query(L, R, l, mid, rt<<1);
        if (R > mid)
            ans += query(L, R, mid+1, r, rt<<1|1);
        pushUp(rt, 1);
        return ans;
    }
}