package july.daily;

import java.util.ArrayList;
import java.util.List;

public class Class735 {

    public static void main(String[] args) {
        int arr[] = new int[]{-2,-1,1,2};
        int ans[] = asteroidCollision(arr);
        for (int i : ans)
            System.out.println(i);
    }

    public static int[] asteroidCollision(int[] asteroids) {
        List<Integer> list = new ArrayList<>();
        List<Integer> iter = new ArrayList<>();
        for (int i : asteroids) {
            list.add(i);
            iter.add(i);
        }
        int i = 0;
        while (list.size() >= 2){
            int j = i + 1;
            if ((list.get(i) > 0 && list.get(j) > 0) ||
                    (list.get(i) < 0 && list.get(j) < 0) ||
                    (list.get(i) < 0 && list.get(j) > 0)) {
                if (j == list.size() - 1) {
                    break;
                } else {
                    i++;
                    continue;
                }
            } else {
                if (Math.abs(list.get(i)) > Math.abs(list.get(j))) {
                    iter.remove(j);
                } else if(Math.abs(list.get(i)) < Math.abs(list.get(j))){
                    iter.remove(i);
                } else {
                    iter.remove(j);
                    iter.remove(i);
                }
            }
            i++;
            if (iter.size() == 0) {
                return new int[]{};
            } else {
                list = iter;
                i = 0;
            }
        }
        int[] ans = new int[iter.size()];
        int idx = 0;
        for (int k : iter)
            ans[idx++] = k;
        return ans;
    }
}
