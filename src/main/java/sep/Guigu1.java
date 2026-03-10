package sep;

import java.util.*;

public class Guigu1 {

    public static void main(String[] args) {
        int []ma = new int[]{10,2,6,1};
        System.out.println(lastMaterial(ma));
    }

    public static int lastMaterial(int[] material) {
        PriorityQueue<Integer> queue = new PriorityQueue<>((a, b) -> b - a);
        int n = material.length;
        for (int i = 0; i < n; i++) {
            queue.add(material[i]);
        }
        int ans = 0;
        while (!queue.isEmpty()) {
            ans = queue.poll();
            if (queue.isEmpty()) {
                break;
            } else {
                ans = Math.abs(ans - queue.poll());
                queue.add(ans);
            }
        }
        return ans;
    }

}

class ReverComparator implements Comparator<Integer> {

    @Override
    public int compare(Integer o1, Integer o2) {
        return o2 - o1;
    }
}