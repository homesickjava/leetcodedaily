package july.race;

import june.segtree.NumArray307;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Stack;

public class SmallestInfiniteSet {

    public static void main(String[] args) {
        SmallestInfiniteSet obj = new SmallestInfiniteSet();
        obj.addBack(2);
        System.out.println(obj.popSmallest());
        System.out.println(obj.popSmallest());
        System.out.println(obj.popSmallest());
        obj.addBack(1);
        System.out.println(obj.popSmallest());
        System.out.println(obj.popSmallest());
        System.out.println(obj.popSmallest());
    }

    int smallest;
    PriorityQueue<Integer> queue = null;

    public SmallestInfiniteSet() {
        smallest = 1;
        queue = new PriorityQueue<>();
    }

    public int popSmallest() {
        if (queue.isEmpty()) {
            int ans = smallest;
            ++smallest;
            return ans;
        } else {
            return queue.poll();
        }
    }

    public void addBack(int num) {
        if (smallest > num && !queue.contains(num)) {
            queue.add(num);
        }
    }

}
