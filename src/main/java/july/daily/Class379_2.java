package july.daily;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class PhoneDirectory2 {

    public static void main(String[] args) {
        PhoneDirectory2 obj = new PhoneDirectory2(1);
        System.out.println(obj.check(0));
        System.out.println(obj.get());
        System.out.println(obj.check(0));
        System.out.println(obj.get());
    }

    Queue<Integer> queue;

    public PhoneDirectory2(int maxNumbers) {
        queue = new LinkedList<>();
        for (int i = 0; i < maxNumbers; i++) {
            queue.add(i);
        }
    }

    public int get() {
        if (queue.size() == 0)
            return -1;
        return queue.poll();
    }

    public boolean check(int number) {
        if (queue.size() == 0)
            return false;
        return queue.contains(number);
    }

    public void release(int number) {
        if (!queue.contains(number))
            queue.add(number);
    }
}
