package oct.interview.microsoft;


import common.ListNode;

import java.util.*;

public class Class1 {

    public static void main(String[] args) {
        int [][]pre = new int[][]{{1,0},{2,0},{3,1},{3,2}};
        int ans[] = findOrder(4, pre);
        for (int k : ans)
            System.out.println(k);
    }

    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        int ans[] = new int[numCourses];
        if (prerequisites == null || prerequisites.length == 0) {
            return ans;
        }
        Deque<Integer> deque = new LinkedList<>();
        deque.addLast(prerequisites[0][1]);
        deque.addFirst(prerequisites[0][0]);
        for (int i = 1; i < prerequisites.length; i++) {
            int t = deque.getLast();
            int f = deque.getFirst();
            if (prerequisites[i][0] == t) {
                deque.addLast(prerequisites[i][0]);
            } else if (prerequisites[i][1] == t) {
                deque.addFirst(prerequisites[i][0]);
            } else if (prerequisites[i][1] == f) {
                deque.addFirst(prerequisites[i][1]);
            } else if (prerequisites[i][0] == f) {
                deque.addLast(prerequisites[i][1]);
            }
        }
        return null;
    }


    public static int[] findOrder3(int numCourses, int[][] prerequisites) {
        int ans[] = new int[numCourses];
        if (prerequisites == null || prerequisites.length == 0) {
            return ans;
        }
        Stack<Integer> stack = new Stack<>();
        Set<Integer> set = new HashSet<>();
        stack.add(prerequisites[0][1]);
        set.add(prerequisites[0][0]);
        for (int i = 1; i < prerequisites.length; i++) {
            int cur = stack.peek();
            if (prerequisites[i][0] == cur) {
                if (set.contains(prerequisites[i][1])) {
                    return ans;
                } else {
                    stack.add(prerequisites[i][1]);
                }
            }
        }
        Set<Integer> full = new HashSet<>();
        for (int i = 0; i < numCourses; i++) {
            full.add(i);
        }
        full.removeAll(stack);
        int res[] = new int[numCourses];
        int index = 0;
        while (!stack.isEmpty()) {
            res[index++] = stack.pop();
        }
        for (int k : full) {
            res[index++] = k;
        }
        return res;
    }

    public static int[] findOrder2(int numCourses, int[][] prerequisites) {
        int ans[] = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            ans[i] = i;
        }
        int res[] = new int[numCourses];
        if (prerequisites == null || prerequisites.length == 0) {
            return ans;
        }
        ListNode node = new ListNode(prerequisites[0][0], new ListNode(prerequisites[0][1]));
        ListNode head = node;
        Set<Integer> set = new HashSet<>();
        set.add(node.val);
        node = node.next;
        for (int i = 1; i < prerequisites.length; i++) {
            if (isRecycle(head, set)) {
                return ans;
            } else {
                if (prerequisites[i][0] == node.val) {
                    node.next = new ListNode(prerequisites[0][1]);
                }
            }
        }
        Stack<ListNode> stack = new Stack<>();
        stack.add(head);
        int index= 0;
        while (!stack.isEmpty() && index < numCourses) {
            res[index++] = stack.pop().val;
        }
        return res;
    }

    public static boolean isRecycle(ListNode head, Set<Integer> set) {
        ListNode next = null;
        if (head != null) {
            next = head.next;
            if (!set.contains(next.val))
                set.add(next.val);
            else
                return true;
        }
        isRecycle(next, set);
        return false;
    }

}
