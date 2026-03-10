package august.daily;

import java.util.*;

public class Class636 {

    public static void main(String[] args) {
        List<String> logs = new ArrayList<>();
        logs.add("0:start:0");
        logs.add("0:start:2");
        logs.add("0:end:5");
        logs.add("1:start:6");
        logs.add("1:end:6");
        logs.add("0:end:7");
        int ans[] = exclusiveTime(2, logs);
        for (int k : ans)
            System.out.println(k);
    }

    public static int[] exclusiveTime(int n, List<String> logs) {
        int ans[] = new int[n];
        Stack<Integer> stack = new Stack<>();
        int cur = -1;
        for (String s : logs) {
            String arr[] = s.split(":");
            int type = Integer.parseInt(arr[0]);
            int time = Integer.parseInt(arr[2]);
            if (arr[1].equals("start")) {
                if (!stack.isEmpty())
                    ans[stack.peek()] += time - cur;
                stack.add(type);
                cur = time;
            } else {
                ans[stack.pop()] += time - cur + 1;
                cur = time + 1;
            }
        }
        return ans;
    }

}
