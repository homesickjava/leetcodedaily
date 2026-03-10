package july.daily;

import java.util.*;

public class UnionFind749 {

    public static void main(String[] args) {
//        int[][] isinfected = new int[][] {{0,1,0,0,0,0,0,1},{0,1,0,0,0,0,0,1},{0,0,0,0,0,0,0,1},{0,0,0,0,0,0,0,0}};
        int [][]isinfected = new int[][]{
                {1,1,1,0,0,0,0},
                {0,0,0,0,0,1,1},
                {0,0,0,0,0,0,1},
                {0,0,1,0,0,0,0},
                {0,0,1,0,0,0,0},
                {0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0}
        };
        UnionFind749 uf = new UnionFind749(isinfected);
        System.out.println(uf.containVirus(isinfected, uf));
    }

    private int[] parent;
    private int[] size;
    private int[] help;
    private int[] walls;
    private int col;
    private int sets;
    private int l[], r[], u[], d[];
    private Set<Integer> faSet;
    private int minInfect;

    public UnionFind749(int [][]isInfected) {
        col = isInfected[0].length;
        sets = 0;
        int row = isInfected.length;
        int len = row * col;
        parent = new int[len];
        size = new int[len];
        help = new int[len];
        walls = new int[len];
        l = new int[len];
        r = new int[len];
        d = new int[len];
        u = new int[len];
        faSet = new HashSet<>();
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                int idx = index(i, j);
                parent[idx] = idx;
                if (isInfected[i][j] == 1) {
                    size[idx] = 1;
                    sets++;
                    l[idx] = j;
                    r[idx] = j + 1;
                    u[idx] = i;
                    d[idx] = i + 1;
                }
            }
        }
    }

    private int index(int r, int c) {
        return r * col + c;
    }

    private int find(int i) {
        int hi = 0;
        while (i != parent[i]) {
            help[hi++] = i;
            i = parent[i];
        }
        for (hi--; hi >= 0; hi--) {
            parent[help[hi]] = i;
        }
        return i;
    }

    public void union(int r1, int c1, int r2, int c2, int fullrow, int fullcol) {
        int i1 = index(r1,c1);
        int i2 = index(r2, c2);
        int f1 = find(i1);
        int f2 = find(i2);
        if (f1 != f2) {
            if (size[f1] >= size[f2]) {
                size[f1] += size[f2];
                parent[f2] = f1;

                //-----------------------计算墙的数量--------------------
                int oldl = l[f1], oldr = r[f1], oldu = u[f1], oldd=d[f1];
                l[f1] = Math.min(c1, Math.min(c2, l[f1]));
                int templ = Math.min(c1, Math.min(c2, l[f1]));
                int tempr = Math.max(r[f1], r[f2]);
                r[f1] = l[f1] + (tempr - templ);
                u[f1] = Math.min(r1, Math.min(r2, u[f1]));
                int tempu = Math.min(r1, Math.min(r2, u[f1]));
                int tempd = Math.max(d[f1], d[f2]);
                d[f1] = u[f1] + (tempd - tempu);
                walls[f1] = (r[f1] - l[f1]) * 2 + (d[f1] - u[f1]) * 2;
                if (u[f1] == 0)
                    walls[f1] -= (r[f1] - l[f1]);
                if (d[f1] == fullrow)
                    walls[f1] -= (r[f1] - l[f1]);
                if (l[f1] == 0)
                    walls[f1] -= (d[f1] - u[f1]);
                if (r[f1] == fullcol)
                    walls[f1] -= (d[f1] - u[f1]);
                if (c1 == c2 && r[f1]-l[f1]>1 && (oldu!=u[f1] || oldd!=d[f1]))
                    walls[f1] += Math.abs(r1 - r2);
                if (r1 == r2 && d[f1]-u[f1]>1 && (oldl!=l[f1] || oldu!=u[f1]))
                    walls[f1] += Math.abs(c1 - c2);
                //-----------------------计算墙的数量--------------------
                faSet.add(f1);
            } else {
                size[f2] += size[f1];
                parent[f1] = f2;

                //-----------------------计算墙的数量--------------------
                l[f2] = Math.min(c1, Math.min(c2, l[f2]));
                int templ = Math.min(c1, Math.min(c2, l[f2]));
                int tempr = Math.max(r[f2], r[f2]);
                r[f2] = l[f2] + (tempr - templ);
                u[f2] = Math.min(r1, Math.min(r2, u[f2]));
                int tempu = Math.min(r1, Math.min(r2, u[f2]));
                int tempd = Math.max(d[f2], d[f2]);
                d[f2] = u[f2] + (tempd - tempu);
                walls[f2] = (r[f2] - l[f2]) * 2 + (d[f2] - u[f2]) * 2;
                if (u[f2] == 0)
                    walls[f2] -= (r[f2] - l[f2]);
                if (d[f2] == fullrow)
                    walls[f2] -= (r[f2] - l[f2]);
                if (l[f2] == 0)
                    walls[f2] -= (d[f2] - u[f2]);
                if (r[f2] == fullcol)
                    walls[f2] -= (d[f2] - u[f2]);
                if ( c1== c2 && r1 + 1 != d[f2])
                    walls[f2] += Math.abs(r1 - r2);
                if (r1 == r2 && c1 + 1 != r[f2])
                    walls[f2] += Math.abs(c1 - c2);
                //-----------------------计算墙的数量--------------------
                faSet.add(f2);
            }
            sets--;
        }
    }

    private void ufunion(int [][]isInfected, UnionFind749 uf) {
        int row = isInfected.length;
        int col = isInfected[0].length;
        for (int i = 1; i < col; i++) {
            if (isInfected[0][i-1]==1 && isInfected[0][i]==1) {
                uf.union(0, i-1, 0, i, row, col);
            }
        }
        for (int i = 1; i < row; i++) {
            if (isInfected[i-1][0]==1 && isInfected[i][0]==1) {
                uf.union(i-1, 0, i, 0, row, col);
            }
        }
        for (int i = 1; i < row; i++) {
            for (int j = 1; j < col; j++) {
                if (isInfected[i][j] == 1) {
                    if (isInfected[i][j-1] == 1) {
                        uf.union(i, j - 1, i, j, row, col);
                    }
                    if (isInfected[i-1][j] == 1) {
                        uf.union(i-1, j, i, j, row, col);
                    }
                }
            }
        }
    }

    //-----------------------------------------------------------------
    public void process(List<Integer> list, int[][] isInfected) {
        //感染
        for (int li : list){
            List<int[]> idxies = getIdxFromFather(li, isInfected);
            for (int i = 0; i < idxies.size(); i++) {
                int idxpair[] = idxies.get(i);
                int x = idxpair[0];
                int y = idxpair[1];
                infect(isInfected, x - 1, y);
                infect(isInfected, x + 1, y);
                infect(isInfected, x, y - 1);
                infect(isInfected, x, y + 1);
            }
        }
    }
    //-----------------------------------------------------------------


    public UnionFind749 getMinInfectCell(int[][] cloneIsInfected, List<Integer> restfa) {
        UnionFind749 tempSumInfect = null;
        if (restfa.size() == 0) {
            tempSumInfect = new UnionFind749(cloneIsInfected);
            tempSumInfect.ufunion(cloneIsInfected, tempSumInfect);
            return tempSumInfect;
        }
        int minInfect = Integer.MAX_VALUE;
        while (restfa.size() != 0) {
            process(restfa, cloneIsInfected);
            restfa.remove(0);
            tempSumInfect = getMinInfectCell(cloneIsInfected, restfa);
            int nums = 0;
            for (int k : tempSumInfect.faSet)
                nums += tempSumInfect.size[k];
            minInfect = Math.min(minInfect, nums);
        }
        if (tempSumInfect != null)
            tempSumInfect.minInfect = minInfect;
        return tempSumInfect;
    }


    public int containVirus(int[][] isInfected, UnionFind749 uf) {
        uf.ufunion(isInfected, uf);
        int islands = uf.sets;
        if (islands == 0)
            return 0;
        if (islands == 1) {
            int ans = 0;
            for (int f : this.faSet)
                ans += this.walls[f];
            return ans;
        }

        int[][] cloneIsInfected = new int[isInfected.length][isInfected[0].length];
        List<Integer> restfa = new ArrayList<>(this.faSet);
        int minAns = Integer.MAX_VALUE;
        int wallsum = 0;
        for (int curidx = 0; curidx < this.faSet.size(); curidx++) {
            restfa.remove(curidx);
            cloneObj(isInfected, cloneIsInfected);
            UnionFind749 obj = getMinInfectCell(cloneIsInfected, restfa);
            int infectnum = 0;
            for (int k : obj.faSet)
                infectnum += obj.size[k];
            minAns = Math.min(infectnum ,minAns);
            restfa = new ArrayList<>(this.faSet);//重置restfa
            //求出感染细胞个数最少的时候的墙的数量
            if (minAns == infectnum) {
                for (int f : obj.faSet)
                    wallsum += obj.walls[f];
            }
        }
        return wallsum;
    }

    public void cloneObj(int[][] srcInfected, int[][] descInfected) {
        for (int i = 0; i < srcInfected.length; i++) {
            for (int j = 0; j < srcInfected[0].length; j++) {
                descInfected[i][j] = srcInfected[i][j];
            }
        }
    }

    public List<int[]> getIdxFromFather(int f, int[][] isInfected) {
        List<int[]> ans = new ArrayList<>();
        for (int i = 0; i < isInfected.length; i++) {
            for (int j = 0; j < isInfected[0].length; j++) {
                if (isInfected[i][j] == 1) {
                    int fa = find(index(i,j));
                    if (f == fa){
                        int[] idx = new int[2];
                        idx[0] = i;
                        idx[1] = j;
                        ans.add(idx);
                    }
                }
            }
        }
        return ans;
    }

    public void infect(int[][] isInfected, int i, int j) {
        if (i < 0 || i == isInfected.length || j < 0 || j == isInfected[0].length)
            return;
        isInfected[i][j] = 1;
    }

}
