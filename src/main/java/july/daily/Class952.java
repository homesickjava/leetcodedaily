package july.daily;

import java.util.*;

public class Class952 {

    private NodeUnionFind uf;

    public static void main(String[] args) {
        int nums[] = new int[]{4, 6, 15, 35};
        Class952 obj = new Class952();
        System.out.println(obj.largestComponentSize(nums));
    }


    public int largestComponentSize(int[] nums) {
        int n = nums.length;
        int max = Arrays.stream(nums).max().getAsInt();
        uf = new NodeUnionFind(max + 1);
        for (int num : nums) {
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    uf.union(num, i);
                    uf.union(num, num / i);
                }
            }
        }

        int maxsize = 0;
        int count[] = new int[max + 1];
        for (int i = 0; i < n; i++) {
            count[uf.find(nums[i])]++;
            maxsize = Math.max(maxsize, count[uf.find(nums[i])]);
        }
        return maxsize;
    }
}


class NodeUnionFind {
    public int parent[];
    public int size[];

    public NodeUnionFind(int n) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) { // 10000
            parent[i] = i;
        }
    }

    public int find(int i) {
        if (i != parent[i]) {
            i = find(parent[i]);
        }
        return i;
    }

    public void union(int num1, int num2) {
        int f1 = find(num1);
        int f2 = find(num2);
        if (f1 != f2) {
            if (size[f1] > size[f2]) {
                parent[f2] = f1;
            } else if (size[f1] < size[f2]){
                parent[f1] = f2;
            } else {
                parent[f2] = f1;
                size[f1]++;
            }
        }
    }
}