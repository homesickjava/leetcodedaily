package sep;

import java.util.*;

public class Race9253 {

    public static void main(String[] args) {
        int nums[] = new int[]{878724,201541,179099,98437,35765,327555,475851,598885,849470,943442};
        List<Integer> ans = goodIndices(nums, 4);
        for (int k : ans)
            System.out.println(k);
    }

    public static List<Integer> goodIndices(int[] nums, int k) {
        int n = nums.length;
        int L = k;
        int R = n - k;

        List<Integer> ans = new ArrayList<>();
        boolean flag = false;
        boolean calc = false;
        Map<Integer, int[]> map = new HashMap<>();
        for (int i = L; i < R; i++) {
            int left = Math.max(i - k, 0);
            int right = i;
            if (flag) {
                if (i - 1 >= 0 && i + 2 < n && nums[i - 2] >= nums[i - 1] && nums[i + 1] <= nums[i + 2]) {
                    ans.add(i);
                    continue;
                }
            }
            flag = false;
            while (left + 1 < right) {
                if (nums[left] < nums[left + 1]) {
                    flag = true;
                    break;
                } else {
                    if (map.size() == 0) {
                        int[] arrange = new int[2];
                        arrange[0] = left;
                        arrange[1] = left + 1;
                        map.put(i, arrange);
                    } else {
                        for (Map.Entry<Integer, int[]> entry : map.entrySet()) {
                            int arrange[] = entry.getValue();
                            if (arrange[1] == i) {
                                arrange[1] = i + 1;
                                map.put(entry.getKey(), arrange);
                            } else {
                                int[] arr2 = new int[2];
                                arr2[0] = left;
                                arr2[1] = left + 1;
                                map.put(i, arr2);
                            }
                        }
                    }
                }
                ++left;
            }
            if (!flag) {
                left = i + 1;
                right = Math.min(i + k + 1, n);
                while (left + 1 < right) {
                    if (nums[left] > nums[left + 1]) {
                        flag = true;
                        break;
                    }
                    ++left;
                }
                if (!flag)
                    ans.add(i);
            }
        }
        return ans;
    }

}
