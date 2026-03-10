package lc202403;


class MyStack {

    int []arr = null;
    int l = -1, r = -1;

    public static void main(String[] args) {
        MyStack stack = new MyStack();
        stack.push(1);
        stack.push(2);
        System.out.println(stack.top());
        System.out.println(stack.pop());
        System.out.println(stack.empty());
    }

    public MyStack() {
        arr = new int[400];
    }

    public void push(int x) {
        r++;
        arr[r] = x;
    }

    public int pop() {
        int k = arr[r];
        arr[r--] = 0;
        return k;
    }

    public int top() {
        return arr[r];
    }

    public boolean empty() {
        return l == r;
    }

}
