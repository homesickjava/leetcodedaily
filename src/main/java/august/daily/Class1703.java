package august.daily;

import java.util.*;

public class Class1703 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,0,0,1,0,1};
        System.out.println(minMoves(nums, 2));
    }

    public static int minMoves(int[] nums, int k) {
        int ans = 0;
        int n = nums.length;
        Map<Integer, PersonNode> distinMap = new TreeMap<>((Map<Integer, PersonNode>) new MyComparator());
        int L = -1;
        int R = -1;
        int lastL = -1;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                if (L == -1) {
                    L = i;
                    lastL = L;
                }
            } else {
                if (L != -1) {
                    R = i;
                    int distinct = lastL == -1 ? 0 : L - lastL;
                    distinMap.putIfAbsent(i, new PersonNode(R - L, distinct));
                    L = -1;
                }
            }
        }
        int count = 0;
        L = -1; R = -1;
        while (count < k) {
            for (int key : distinMap.keySet()) {

            }
        }
        return ans;
    }

    static class PersonNode {
        int len;
        int distinct;
        public PersonNode(int len, int distinct) {
            this.len = len;
            this.distinct = distinct;
        }
    }

    static class MyComparator implements Comparator<PersonNode> {
        @Override
        public int compare(PersonNode o1, PersonNode o2) {
            return o1.distinct == o2.distinct ? o2.len - o1.len : o1.distinct - o2.distinct;
        }
    }
}
