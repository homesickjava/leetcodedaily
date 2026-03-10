package august.daily;

import java.util.*;

public class Class1224 {

    public static void main(String[] args) {
        int nums[] = new int[]{10,2,8,9,3,8,1,5,2,3,7,6};
        System.out.println(maxEqualFreq(nums));
    }

    public static int maxEqualFreq(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int k : nums) {
            if (!map.containsKey(k)) {
                map.put(k, 1);
            }
            else {
                map.put(k, map.get(k) + 1);
            }
        }
        int num1 = 0;
        for (int v : map.values()) {
            if (num1 == 0) {
                num1 = v;
            }
            if (num1 != v) {
                num1 = v;
            }
        }
        int ans = process(nums, 0, nums.length - 1, 0, new HashSet<Integer>());
        return ans;
    }

    public static int process(int nums[], int i, int j, int num1, Set<Integer> set) {
        if (set.size() == 3) {
            return j - i ;
        }
        if (i == nums.length - 1) {
            if (set.size() == 2) {
                Iterator<Integer> it = set.iterator();
                int k = it.next();
                int num2 = k == num1 ? it.next() : k;
                if (num1 == 1 || num2 == 1 || num2 - num1 == 1) {
                    return j - i + 1;
                }
            }
        }
        int max = 0;
        max = Math.max(
                process(nums, ++i, j, num1, set),
                process(nums, i, ++j, num1, set)
        );
        return max;
    }

    public static boolean canGreedy(Map<Integer, Integer> map) {
        if (map.isEmpty())
            return true;
        Set<Integer> set = new HashSet<>();
        set.addAll(map.values());
        return set.size() == 1;
    }

    public boolean isOk(Set<Integer> set) {
        if (set.size() == 2) {
            List<Integer> li = new ArrayList<>();
            li.addAll(set);
            if (Math.abs(li.get(0) - li.get(1)) == 1 ) {
                return true;
            }
        }
        result = 0;
        return false;
    }

    public static int maxEqualFreq4(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>();
        for (int i : nums) {
            if (!map.containsKey(i)) {
                map.put(i, 1);
            } else {
                map.put(i, map.get(i) + 1);
            }
        }
        Set<Integer> set = new HashSet<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            list.add(entry);
            set.add(entry.getValue());
        }
        boolean flag = false;
        if (set.size() == 2 && set.contains(1)) {
            flag = true;
            return nums.length;
        }
        int ans = 0;
        int L = 0;
        int R = list.size();
        if (flag) {
            return nums.length;
        }
        for (L = 0; L < R; ) {
            Map.Entry<Integer,Integer> en = list.get(L);
            int val = en.getValue();
            val--;
            en.setValue(val);
            if (isRight(list)) {
                return result;
            } else {

            }
        }
        return ans;
    }

    static int result = 0;
    public static boolean isRight(List<Map.Entry<Integer, Integer>> list) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < list.size(); i++) {
            result += list.get(i).getValue();
            set.add(list.get(i).getValue());
        }
        if (set.size() == 2) {
            List<Integer> li = new ArrayList<>();
            li.addAll(set);
            if (Math.abs(li.get(0) - li.get(1)) == 1 ) {
                return true;
            }
        }
        result = 0;
        return false;
    }

    public static int maxEqualFreq3(int[] nums) {
        Node1224 head = new Node1224(nums[0], 1);
        Node1224 h = head;
        Node1224 tail = null;
        int cur = 1;
        int first = 0;
        for (int i = 1; i < nums.length; i++) {
            cur--;
            Node1224 node = head.getCurrentNode(cur);
            if (node.num == nums[i]) {
                node.num++;
            } else {
                Node1224 next = new Node1224(nums[i], 1);
                node.next = next;
                next.pre = node;
                cur++;
            }
        }
        while (first != cur) {
            Node1224 node = head.getCurrentNode(first);

        }
        return 0;
    }


    public static int maxEqualFreq2(int[] nums) {
        Stack<Node1224> stack = new Stack<>();
        for (int i : nums) {
            if (stack.isEmpty()) {
                stack.add(new Node1224(i, 1));
                continue;
            }
            Node1224 n = stack.peek();
            if (n != null) {
                if ( n.num == i) {
                    n = stack.pop();
                    stack.add(new Node1224(n.num, n.count + 1));
                } else {
                    stack.add(new Node1224(i, 1));
                }
            }
        }
        if (stack.size() == 2) {
            Node1224 n1 = stack.pop();
            Node1224 n2 = stack.pop();
            if (n1.count == n2.count) {
                return nums.length - 1;
            }
        }
        Stack<Node1224> stack2 = new Stack<>();
        while (!stack.isEmpty())
            stack2.add(stack.pop());
        int ans = 0;
        int count = stack2.peek().count;
        while (!stack2.isEmpty()) {
            Node1224 node = stack2.pop();
            if (node.count < count) {
                if (node.count == 1) {
                    ans += 1;
                    if (!stack2.isEmpty()) {
                        ans += stack2.pop().count;
                    }
                    break;
                } else {
                    ans += 1;
                    break;
                }
            } else if (node.count > count) {
                ans += 1;
                break;
            } else {
                if (stack2.isEmpty()) {

                }
            }
            count = node.count;
            ans += count;
        }
        return ans;
    }

}

class Node1224 {
    int num;
    int count;
    public Node1224(int num, int count) {
        this.num = num;
        this.count = count;
    }

    int cur;
    Node1224 head;
    Node1224 tail;
    Node1224 pre;
    Node1224 next;

    public Node1224 getCurrentNode(int cur) {
        int index = 0;
        while (index < cur) {
            head = head.next;
            ++index;
        }
        return head;
    }
}
