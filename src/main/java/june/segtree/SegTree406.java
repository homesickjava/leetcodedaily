package june.segtree;

public class SegTree406 {

    SeTree[] stree = null;
    public int[][] reconstructQueue(int[][] people) {
        return null;
    }

    public SegTree406(int[][] people) {
        int N = people.length;
        stree = new SeTree[N<<2];
    }

    public void build(int l, int r, int rt, SeTree[] stree, int[][] people) {
        if (l == r) {
            SeTree tree = new SeTree(people[l][0], people[l][1]);
            tree.before = 1;
            stree[rt] = tree;
            return;
        }
        int mid = (l + r) >> 1;
        build(l, mid, rt<<1, stree, people);
        build(mid+1, r, rt<<1|1, stree, people);
        pushUp(rt);
    }

    public void pushUp(int rt) {
        SeTree seTree = stree[rt];
        seTree.before = seTree.left.before + seTree.right.before;
    }
}

class SeTree {
    SeTree left;
    SeTree right;
    int h;
    int order;
    int before;

    public SeTree(int h, int order) {
        this.h = h;
        this.order = order;
    }
}