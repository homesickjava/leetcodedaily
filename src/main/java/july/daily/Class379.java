package july.daily;

class PhoneDirectory {
    int size;
    PhontNode head;
    PhontNode tail;

    public PhoneDirectory(int maxNumbers) {
        head = new PhontNode(0);
        PhontNode truehead = head;
        size++;
        head.pre = null;
        for (int i = 0; i < maxNumbers - 1; i++) {
            tail = new PhontNode(i+1);
            head.next = tail;
            tail.pre = head;
            head = tail;
            size++;
        }
        head = truehead;
    }

    public int get() {
        head.next = head;
        head.next.pre = null;
        size--;
        return head.val;
    }

    public boolean check(int number) {
        PhontNode node = head;
        while (node != null) {
            if (node.val == number) {
                return true;
            }
            node = node.next;
        }
        return false;
    }

    public void release(int number) {
        PhontNode node = head;
        while (node != null) {
            if (node.val == number) {
                node.pre.next = node.next;
                node.next.pre = node.pre;
                size--;
                break;
            }
            node = node.next;
        }
    }
}


class PhontNode {
    int val;
    PhontNode pre;
    PhontNode next;

    public PhontNode(int val) {
        this.val = val;
    }

    public PhontNode(int val, PhontNode pre, PhontNode next) {

        this.val = val;
        this.pre = pre;
        this.next = next;
    }
}