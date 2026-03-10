package nov;


import java.util.*;

public class FreqStack {

    public static void main(String[] args) {
        FreqStack fs = new FreqStack();
        fs.push(5);
        fs.push(7);
        fs.push(5);
        fs.push(7);
        fs.push(4);
        fs.push(5);
//        fs.push(1);
//        fs.push(5);
//        fs.push(1);
//        fs.push(6);
        System.out.println(fs.pop());
        System.out.println(fs.pop());
        System.out.println(fs.pop());
        System.out.println(fs.pop());
//        System.out.println(fs.pop());
//        System.out.println(fs.pop());
//        System.out.println(fs.pop());
//        System.out.println(fs.pop());
//        System.out.println(fs.pop());
//        System.out.println(fs.pop());
    }

    PriorityQueue<FreqStackItem> queue = null;
    Map<Integer, Integer> map = null;
    int order = 0;

    public FreqStack() {
        queue = new PriorityQueue<>(new FreqStackItemComparator());
        map = new HashMap<>();
        order = 0;
    }

    public void push(int val) {
        if (map.containsKey(val)) {
            List<FreqStackItem> list = new ArrayList<>();
            while (!queue.isEmpty()) {
                FreqStackItem cur = queue.poll();
                if (cur.val == val) {
                    cur.freq++;
                    cur.orderSet.add(order++);
                    cur.order = cur.orderSet.peek();
                    queue.add(cur);
                    break;
                }
                list.add(cur);
            }
            for (FreqStackItem i : list) queue.add(i);
            list.clear();
        } else {
            PriorityQueue<Integer> orderSet = new PriorityQueue<>((a, b) -> b - a);
            orderSet.add(order++);
            FreqStackItem freqStackItem = new FreqStackItem(val, map.getOrDefault(val, 0) + 1, orderSet);
            freqStackItem.order = orderSet.peek();
            queue.add(freqStackItem);
        }
        map.put(val, map.getOrDefault(val, 0) + 1);
    }

    public int pop() {
        FreqStackItem freqStackItem = queue.poll();
        freqStackItem.freq--;
        freqStackItem.orderSet.poll();
        if (freqStackItem.freq > 0) {
            freqStackItem.order = freqStackItem.orderSet.peek();
            queue.add(freqStackItem);
        } else {
            map.remove(freqStackItem.val);
        }
        return freqStackItem.val;
    }
}

class FreqStackItemComparator implements Comparator<FreqStackItem> {

    @Override
    public int compare(FreqStackItem o1, FreqStackItem o2) {
        return o1.freq == o2.freq
                ? o2.order - o1.order
                : o2.freq - o1.freq;
    }
}

class FreqStackItem {
    int val;
    int freq;
    int order;
    PriorityQueue<Integer> orderSet;

    public FreqStackItem(int val, int freq, PriorityQueue<Integer> orderSet) {
        this.val = val;
        this.freq = freq;
        this.orderSet = orderSet;
    }
}
