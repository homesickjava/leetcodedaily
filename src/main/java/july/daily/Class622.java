package july.daily;

class MyCircularQueue {

    public static void main(String[] args) {
        MyCircularQueue queue = new MyCircularQueue(2);
        System.out.println(queue.enQueue(4));
        System.out.println(queue.Rear());
        System.out.println(queue.enQueue(9));
        System.out.println(queue.deQueue());
        System.out.println(queue.Front());
        System.out.println(queue.deQueue());
        System.out.println(queue.deQueue());
        System.out.println(queue.isEmpty());
        System.out.println(queue.deQueue());
        System.out.println(queue.enQueue(6));
        System.out.println(queue.deQueue());
        System.out.println(queue.enQueue(4));
    }

    int arr[];
    int begin;
    int end;
    int size;
    int len;

    public MyCircularQueue(int k) {
        arr = new int[k];
        begin = 0;
        end = -1;
        size = 0;
        len = k;
    }

    public int getNextIndex(int idx) {
        if (idx == len - 1) {
            return 0;
        }
        return idx+1;
    }

    public boolean enQueue(int value) {
        if (size >= len)
            return false;
        end = getNextIndex(end);
        arr[end] = value;
        size++;
        return true;
    }

    public boolean deQueue() {
        if (size == 0)
            return false;
        arr[begin] = 0;
        begin = getNextIndex(begin);
        size--;
        return true;
    }

    public int Front() {
        if (size == 0)
            return -1;
        int ans = arr[begin];
        return ans;
    }

    public int Rear() {
        if (size == 0)
            return -1;
        if (end == -1)
            return arr[0];
        return arr[end];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == len;
    }


}
