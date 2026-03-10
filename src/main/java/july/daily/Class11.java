package july.daily;

import java.util.Arrays;
import java.util.Comparator;
/*
public class Class11 {

    public static void main(String[] args) {
        int height[] = new int[]{1,2,1};//{1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }

    public static int maxArea(int[] height) {
        int n = height.length;
        Program11Node []prom = new Program11Node[n];
        for (int i = 0; i < height.length; i++) {
            prom[i] = new Program11Node(height[i], i);
        }
        Arrays.sort(prom, new Program11Comparator());
        int h = prom[0].h;
        int l = prom[0].l;
        int maxh = h;
        int ans = 0;
        for (int i = 1; i < prom.length; i++) {
            if (prom[i].h > h || prom[i].l > l) {
                ans = Math.max(ans, Math.abs(prom[i].l - l) * Math.min(h, prom[i].h));
            }
        }
        return ans;
    }

}

class Program11Node {
    int h;
    int l;
    public Program11Node(int h, int l) {
        this.h = h;
        this.l = l;
    }
}

class Program11NdoeComparator implements Comparator<Program11Node> {
    @Override
    public int compare(Program11Node o1, Program11Node o2) {
        return o1.h != o2.h ? o2.h - o1.h : o1.l - o2.l;
    }
}

class Program11 {
    Program11Node n1;
    Program11Node n2;
    public Program11(Program11Node n1, Program11Node n2) {
        this.n1 = n1;
        this.n2 = n2;
    }
}

class Program11Comparator implements Comparator<Program11> {
    @Override
    public int compare(Program11 o1, Program11 o2) {
        int h1 = Math.min(o1.h1, o1.h2);
        int h2 = Math.min(o2.h1, o2.h2);
        int l1 = Math.abs(o1.l1 - o1.l2);
        int l2 = Math.abs(o2.l1 - o2.l2);
        int ans1 = h1 * l1;
        int ans2 = h2 * l2;
        return ans2 - ans1;
    }
}
*/