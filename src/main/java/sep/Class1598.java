package sep;

import java.util.Stack;

public class Class1598 {

    public static void main(String[] args) {
        String[] logs = new String[]{"d1/","../","../","../"};
        System.out.println(minOperations(logs));
    }


    public static int minOperations(String[] logs) {
        int ans = 0;
        for (String s : logs) {
            if (s.equals("./")) {
                continue;
            } else if (s.equals("../")) {
                ans = Math.max(0, --ans);
            } else {
                ++ans;
            }
        }
        return ans;
    }

    public static int minOperations2(String[] logs) {
        Stack<String> stack = new Stack<>();
        for (String s : logs) {
            if (s.equals("./")) {
                continue;
            } else if (s.equals("../")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                stack.push(s);
            }
        }
        return stack.size();
    }


}
