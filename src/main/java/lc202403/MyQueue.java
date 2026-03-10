package lc202403;

class MyQueue {

    public static void main(String[] args) {
        MyQueue queue = new MyQueue();
        queue.push(1);
        queue.push(2);
        System.out.println(queue.peek());
        System.out.println(queue.pop());
        System.out.println(queue.empty());
    }

    int arr[] = null;
    int l = 0, r = 0;

    public MyQueue() {
        arr = new int[400];
    }

    public void push(int x) {
        arr[r++] = x;
    }

    public int pop() {
        int k = arr[l];
        arr[l] = 0;
        l++;
        return k;
    }

    public int peek() {
        return arr[l];
    }

    public boolean empty() {
        return l == r;
    }
}
