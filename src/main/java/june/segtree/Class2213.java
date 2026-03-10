package june.segtree;

public class Class2213 {

    public static void main(String[] args) {
        Class2213 obj = new Class2213();
        String s = "abyzz";
        String query = "aa";
        int[] qurInd = new int[]{2,1};
        int ans[] = obj.longestRepeating(s, query, qurInd);
        for (int i : ans)
            System.out.println(i);
    }

    public int[] longestRepeating(String s, String queryCharacters, int[] queryIndices) {
        char[] ch = s.toCharArray();
        char[] replace = queryCharacters.toCharArray();
        int N = ch.length;
        int m = queryCharacters.length();
        Node node = new Node(1, m);
        node.cs = ch;
        node.tr = new Node[N<<2];
        node.build(1, N, 1);
        int ans[] = new int[m];
        for (int i = 0; i < m; i++) {
            node.update(1, queryIndices[i]+1, replace[i]);
            ans[i] = node.query(1, 1, N);
        }
        return ans;
    }


    class Node {
        int l, r, len;
        int mid, pre, suf;
        char[] cs;
        Node[] tr;
        public Node(int l, int r) {
            this.l = l;
            this.r = r;
            mid = pre = suf = 1;
            len = r - l + 1;
        }

        public void build(int l, int r, int rt) {
            tr[rt] = new Node(l, r);
            if (l == r) return;
            int mid = (l + r) >> 1;
            if (l <= mid) {
                build(l, mid, rt<<1);
            }
            if (r > mid) {
                build(mid+1, r, rt<<1|1);
            }
            pushUp(rt);
        }

        public void pushUp(int rt) {
            Node node = tr[rt];
            Node left = tr[rt<<1];
            Node right = tr[rt<<1|1];
            node.pre = left.pre;
            node.suf = right.suf;
            node.mid = Math.max(left.mid, right.mid);
            char ac = cs[left.r-1], bc = cs[right.l - 1];
            if (ac == bc) {
                node.mid = Math.max(node.mid, (left.suf + right.pre));
                if (left.pre == left.len)
                    node.pre = left.len + right.pre;
                if (right.suf == right.len)
                    node.suf = left.suf + right.len;
            }
        }

        public void update(int rt, int x, char c) {
            if (tr[rt].l == x && tr[rt].r == x) {
                cs[x - 1] = c;
                return;
            }
            int mid = (tr[rt].l + tr[rt].r) >> 1;
            if (x <= mid) update(rt<<1, x, c);
            if (x > mid) update(rt<<1|1, x, c);
            pushUp(rt);
        }

        public int query(int rt, int l, int r) {
            if (l <= tr[rt].l && tr[rt].r <= r) {
                return tr[rt].mid;
            }
            int mid = (tr[rt].l + tr[rt].r) >> 1;
            int ans = 0;
            if (l <= mid) {
                ans = query(rt<<1, l, mid);
            }
            if (r > mid) {
                ans = Math.max(ans, query(rt<<1|1, mid+1, r));
            }
            return ans;
        }
    }
}
