package june.segtree;

import com.sun.nio.sctp.SctpStandardSocketOptions;

import java.util.*;

/**
 *   <<1  是 乘以2
 *   >>1  是 除以2
 */
public class Class218 {

    public static void main(String[] args) {
        int[][] buildings = new int[][]{{2,9,10},{3,7,15},{5,12,12},{15,20,10},{19,24,8}};
//        int[][] buildings = new int[][]{{1,2,1},{1,2,2},{1,2,3},{2,3,1},{2,3,2},{2,3,3}};
//        int[][] buildings = new int[][]{{4,9,10},{4,9,15},{4,9,12},{10,12,10},{10,12,8}};
//        int[][] buildings = new int[][]{{3,7,8},{3,8,7},{3,9,6},{3,10,5},{3,11,4},{3,12,3},{3,13,2},{3,14,1}};
//        int[][] buildings = new int[][]{{1,38,219},{2,19,228},{2,64,106},{3,80,65},{3,84,8},{4,12,8},{4,25,14},{4,46,225},{4,67,187},{5,36,118},{5,48,211},{5,55,97},{6,42,92},{6,56,188},{7,37,42},{7,49,78},{7,84,163},{8,44,212},{9,42,125},{9,85,200},{9,100,74},{10,13,58},{11,30,179},{12,32,215},{12,33,161},{12,61,198},{13,38,48},{13,65,222},{14,22,1},{15,70,222},{16,19,196},{16,24,142},{16,25,176},{16,57,114},{18,45,1},{19,79,149},{20,33,53},{21,29,41},{23,77,43},{24,41,75},{24,94,20},{27,63,2},{31,69,58},{31,88,123},{31,88,146},{33,61,27},{35,62,190},{35,81,116},{37,97,81},{38,78,99},{39,51,125},{39,98,144},{40,95,4},{45,89,229},{47,49,10},{47,99,152},{48,67,69},{48,72,1},{49,73,204},{49,77,117},{50,61,174},{50,76,147},{52,64,4},{52,89,84},{54,70,201},{57,76,47},{58,61,215},{58,98,57},{61,95,190},{66,71,34},{66,99,53},{67,74,9},{68,97,175},{70,88,131},{74,77,155},{74,99,145},{76,88,26},{82,87,40},{83,84,132},{88,99,99}};
        Class218 obj = new Class218();
        List<List<Integer>> skyline = obj.getSkyline(buildings);
        for (int i = 0; i < skyline.size(); i++) {
            List<Integer> list = skyline.get(i);
            for (int j : list)
                System.out.print(j+" ");
            System.out.println();
        }
    }

    public List<List<Integer>> getSkyline(int[][] buildings) {
        Arrays.sort(buildings, new BuildingComparator());
        List<Integer> li = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        int n = buildings.length;
        int []item = buildings[0];
        int []lh = new int[2];
        lh[0] = item[0];
        lh[1] = item[2];
        li.add(lh[0]);
        li.add(lh[1]);
        ans.add(li);
        int []rh = new int[2];
        rh[0] = item[1];
        rh[1] = item[2];
        int maxr = item[1];
        int maxh = item[2];
        for (int i = 1; i < n; i++) {
            int build[] = buildings[i];
            if (lh[0] > maxr) {
                li = new ArrayList<>();
                li.add(maxr);
                li.add(0);
                ans.add(li);
                maxr = 0;
                maxh = 0;
            }
            if (lh[1] < build[2]) {
                lh[0] = Math.max(rh[0], build[0]);
                lh[1] = Math.min(lh[1], build[2]);
                rh[0] = Math.max(rh[0], build[1]);
                rh[1] = Math.min(rh[1], build[2]);
                li = new ArrayList<>();
                li.add(rh[0]);
                li.add(rh[1]);
                ans.add(li);
            } else {
                lh[0] = Math.max(lh[0], build[0]);
                lh[1] = Math.max(lh[1], build[2]);
                rh[0] = Math.min(rh[0], build[1]);
                rh[1] = Math.min(rh[1], build[2]);
                li = new ArrayList<>();
                li.add(lh[0]);
                li.add(lh[1]);
                ans.add(li);
            }
            maxr = rh[0];
            maxh = lh[1];
        }
        return ans;
    }

    class BuildingComparator implements Comparator<int[]> {
        @Override
        public int compare(int[] o1, int[] o2) {
            return o1[0] == o2[0] ? o1[2] == o2[2] ? o2[1] - o1[1] : o2[2] - o1[2] : o1[0] - o2[0];
        }
    }


    Map<Integer, Integer> map = new HashMap<>();
    public Map<Integer, Integer> index(int[][] buildings) {
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < buildings.length; i++) {
            set.add(buildings[i][0]);
            set.add(buildings[i][1]);
        }
        int count = 0;
        for (int i : set) {
            map.put(i, ++count);
        }
        return map;
    }

    public int getOriginIdx(int value) {
        for (int i : map.keySet()) {
            if (map.get(i) == value) {
                return i;
            }
        }
        return 0;
    }

    public List<List<Integer>> getSkyline2(int[][] buildings) {
        Map<Integer, Integer> map = index(buildings);
        int N = map.size();
        SegTree218 st = new SegTree218(map.size());
        Map<Integer, Integer> leftHeightMap = new TreeMap<>();
        List<List<Integer>> ans2 = new ArrayList<>();
        int left = buildings[0][0];
        int right = 0;
        int height2 = 0;
        List<List<Integer>> validArr = new ArrayList<>();
        List<List<Integer>> copy = new ArrayList<>();
        for (int i = 0; i < buildings.length; i++) {
            List<Integer> list = new ArrayList<>();
            list.add(buildings[i][0]);
            list.add(buildings[i][1]);
            list.add(buildings[i][2]);
            validArr.add(list);
            copy.add(list);
        }
        for (int i = 0; i < buildings.length; i++) {
            for (List<Integer> item : validArr) {
                if (item.get(0) >= buildings[i][0]) {
                    if (item.get(0) >= buildings[i][0] &&
                            item.get(1) <= buildings[i][1] &&
                            item.get(2) <= buildings[i][2]) {
                        copy.remove(item);
                    }
                }
            }
        }
        for (int i = 0; i < copy.size(); i++) {
            int L = map.get(copy.get(i).get(0));
            int R = map.get(copy.get(i).get(1));
            if (i == 0) {
                left = L; right = R;
            }
            int height = 0;
            if ((left <= L && right >= R) || L >= right || i == 0) {
                int oldh = st.query(L, L, 1, N, 1);
                height = Math.max(oldh, copy.get(i).get(2));
                if (left <= L && right >= R && height <= oldh) {
                    continue;
                }
                if (L >= right) {
                    if (L > right) {
                        leftHeightMap.put(getOriginIdx(right), 0);
                    }
                    if (oldh == 0) {
                        if (L > 1) {
                            oldh = st.query(L - 1, L - 1, 1, N, 1);
                        } else {
                            oldh = st.query(L, L, 1, N, 1);
                        }
                    }
                    if (height != oldh) {
                        leftHeightMap.put(getOriginIdx(L), height);
                    }
                }
                if (L >= left && R <= right && height > oldh) {
                    leftHeightMap.put(getOriginIdx(L), height);
                }
                if ((L == right || R == right) && i != 0) {
                    st.update(L, R, 1, N, height, 1);
                } else {
                    st.update(L, R - 1, 1, N, height, 1);
                }
            }
            else if (R > right) {
                int h = 0;
                if (L > 1) {
                    h = st.query(L - 1, L - 1, 1, N, 1);
                } else {
                    h = st.query(L, L, 1, N, 1);
                }
                if (copy.get(i).get(2) > h) {
                    leftHeightMap.put(copy.get(i).get(0), copy.get(i).get(2));
                    right = R;
                    if (L > 1) {
                        st.update(L, R - 1, 1, N, copy.get(i).get(2), 1);
                    } else {
                        st.update(L, R, 1, N, copy.get(i).get(2), 1);
                    }
                    continue;
                } else {
                    for (int j = L; j <= R; j++) {
                        height = Math.max(copy.get(i).get(2), st.query(j, j, 1, N, 1));
                        if (height > h) {
                            leftHeightMap.put(getOriginIdx(j), height);
                            st.update(j, R - 1, 1, N, height, 1);
                            break;
                        }
                    }
                    st.update(L, R - 1, 1, N, height, 1);
                }
            }
            if(L >= right) {
                left = L;
                right = R;
            } else {
                left = Math.min(left, L);
                right = Math.max(right, R);
            }
        }
        leftHeightMap.put(getOriginIdx(right), 0);
        for (int key : leftHeightMap.keySet()) {
            List<Integer> list = new ArrayList<>();
            list.add(key);
            list.add(leftHeightMap.get(key));
            ans2.add(list);
        }
        return ans2;
    }
}

class SegTree218 {
    public int[] arr;
    public int[] change;
    public int[] height;
    public int[] max;
    public boolean[] update;

    public SegTree218(int N) {
        arr = new int[N<<2];
        change = new int[N<<2];
        height = new int[N<<2];
        max = new int[N<<2];
        update = new boolean[N<<2];
    }

    public void pushDown(int rt) {
        if (update[rt]) {
            update[rt<<1] = true;
            update[rt<<1|1] = true;
            change[rt<<1] = change[rt];
            change[rt<<1|1] = change[rt];
            height[rt<<1] = change[rt];
            height[rt<<1|1] = change[rt];
            max[rt<<1] = max[rt];
            max[rt<<1|1] = max[rt];
            update[rt] = false;
        }
    }

    public void pushUp(int rt) {
        max[rt] = Math.max(max[rt<<1], max[rt<<1|1]);
    }

    public void update(int L, int R, int l, int r, int C, int rt) {
        if (L <= l && r <= R ) {
            update[rt] = true;
            change[rt] = C;
            height[rt] = C;
            max[rt] = Math.max(height[rt], max[rt]);
            return;
        }
        pushDown(rt);
        int mid = (l + r) >> 1;
        if (L <= mid) {
            update(L, R, l, mid, C, rt<<1);
        }
        if (R > mid) {
            update(L, R, mid+1, r, C, rt<<1|1);
        }
        pushUp(rt);
    }

    public int query(int L, int R, int l, int r, int rt) {
        if (L <= l && r <= R) {
            return height[rt];
        }
        pushDown(rt);
        int mid = (l + r) >> 1;
        int left = 0;
        int right = 0;
        if (L <= mid) {
            left = query(L, R, l, mid, rt<<1);
        }
        if (R > mid) {
            right = query(L, R, mid+1, r, rt<<1|1);
        }
        pushUp(rt);
        return Math.max(left, right);
    }
}
