package nov;


import java.util.*;

public class Class22 {

    public static void main(String[] args) {
        Class22 obj = new Class22();
        int k = 4;
        List<String> ans = obj.generateParenthesis(k);
        for (String v : ans)
            System.out.println(v);
    }


    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        if (n == 1) {
            ans.add("()");
            return ans;
        }
        char[] arr = new char[n * 2];
        process1(arr, 0, ans);
        return ans;
    }

    public void process1(char[] arr, int i, List<String> result) {
        if (i == arr.length) {
            if (valid(arr))
                result.add(String.valueOf(arr));
        } else {
            arr[i] = '(';
            process1(arr, i + 1, result);
            arr[i] = ')';
            process1(arr, i + 1, result);
        }
    }

    public List<String> generateParenthesis4(int n) {
        List<String> ans = new ArrayList<>();
        if (n == 1) {
            ans.add("()");
            return ans;
        }
        char[] arr = new char[2 * n];
        process(arr, 0, ans);
        return ans;
    }

    public void process(char[] arr, int i, List<String> ans) {
        if (i == arr.length) {
            if (valid(arr))
                ans.add(String.valueOf(arr));
        } else {
            arr[i] = '(';
            process(arr, i + 1, ans);
            arr[i] = ')';
            process(arr, i + 1, ans);
        }
    }

    public boolean valid(char arr[]) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '(')
                count++;
            else count--;

            if (count < 0)
                return false;
        }
        return count == 0;
    }


    public List<String> generateParenthesis3(int n) {
        List<String> ans = new ArrayList<>();
        if (n == 1) {
            ans.add("()");
            return ans;
        }
        List<String> res = generateParenthesis(n - 1);
        for (String v : res) {
            ans.add("()" + v);
            ans.add(v + "()");
            ans.add("(" + v + ")");
        }
        List<String> distinctAns = new ArrayList<>();
        for (String s : ans)
            if (!distinctAns.contains(s))
                distinctAns.add(s);
        return distinctAns;
    }




    public List<String> generateParenthesis2(int n) {
        Set<String> ans = new HashSet<>();
        List<String> res = new ArrayList<>();
        if (n == 1) {
            res.add("()");
            return res;
        }
        ParentLeve pl = new ParentLeve("()", 1);
        Stack<ParentLeve> stack = new Stack<>();
        stack.add(pl);
        while (!stack.isEmpty() && n > 0) {
            ParentLeve cur = stack.pop();
            if (cur.height > n) {
                continue;
            }
            if (cur.height == n) {
                ans.add(cur.parent);
            }
            ParentLeve objL = new ParentLeve("()" + cur.parent, cur.height + 1);
            ParentLeve objR = new ParentLeve("(" + cur.parent + ")", cur.height + 1);
            ParentLeve objC = new ParentLeve(cur.parent + "()", cur.height + 1);
            stack.add(objL);
            stack.add(objR);
            stack.add(objC);
        }
        for (String k : ans)
            res.add(k);
        return res;
    }

    class ParentLeve {
        String parent;
        int height;
        public ParentLeve(String parent, int height) {
            this.parent = parent;
            this.height = height;
        }
    }

    public void process1(int cur, int rest, String path, Set<String> ans) {
        if (rest == 1) {
            ans.add("()");
        }

    }


    public String[] process(int cur, int rest, List<String> ans, String[][][]dp) {
        if (rest == 1) {
            dp[cur][rest][0] = "()";
            dp[cur][rest][1] = "()";
            return dp[cur][rest];
        }
        if (rest < 0) {
            return dp[cur][rest];
        }
        dp[cur][rest][0] = "(" + process(cur + 1, rest - 1, ans, dp)[0] + ")";
        dp[cur][rest][1] = "(" + process(cur + 1, rest - 1, ans, dp)[1] + ")";
        if (rest == 0) {
            ans.add(dp[cur][rest][0]);
            ans.add(dp[cur][rest][1]);
        }
        dp[cur][rest][0] = "()" + process(cur + 1, rest - 1, ans, dp)[0];
        dp[cur][rest][0] = "()" + process(cur + 1, rest - 1, ans, dp)[1];
        if (rest == 0) {
            ans.add(dp[cur][rest][0]);
            ans.add(dp[cur][rest][1]);
        }
        return dp[cur][rest];
    }

}
