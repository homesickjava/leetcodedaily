package nov;

import java.lang.reflect.Parameter;
import java.sql.ResultSet;
import java.util.Currency;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Class736 {

    public static void main(String[] args) {
        String s = "(let x 2 (mult x (let x 3 y 4 (add x y))))";
        Class736 obj = new Class736();
        System.out.println(obj.evaluate(s));
    }

    public int evaluate(String expression) {
        return 0;
    }

    public String calc(String expr, String opr, String param1, String value1, String param2, String value2) {
        if (expr.indexOf("(") == -1 && expr.indexOf(")") == -1) {
            String []arr = expr.split(" ");
            opr = arr[0];
            //最内层表达式
            if (opr.equals("add") || opr.equals("mult")) {
                int result = 0;
                if (value1 != null && value2 != null) {
                    if (opr.equals("add")) {
                        result = Integer.parseInt(value1) + Integer.parseInt(value2);
                    } else {
                        result = Integer.parseInt(value1) * Integer.parseInt(value2);
                    }
                    return String.valueOf(result);
                }
            } else {

            }
        }
        return null;
    }

    public int evaluate2(String expression) {
        Queue<String> queue = new LinkedList<>();
        expression = expression.replaceAll("\\(", "").replaceAll("\\)", "");
        String []arr = expression.split(" ");
        for (int i = 0; i < arr.length; i++) {
            queue.add(arr[i]);
        }
        Stack<Parameter> stack = new Stack<>();
        Parameter initParam = new Parameter(null, null, Integer.MAX_VALUE + 1, Integer.MAX_VALUE + 1, null);
        stack.add(initParam);
        while (!queue.isEmpty()) {
            Parameter cur = null;
            if (!stack.isEmpty()) {
                cur = stack.pop();
            }
            int result = 0;
            String s1 = queue.poll();
            if (cur.operator != null && cur.parameter1 != null && cur.parameter2 != null &&
                cur.value1 != Integer.MAX_VALUE + 1 && cur.value2 != Integer.MAX_VALUE + 1) {
                if (cur.operator.equals("add"))
                    result = (int)(cur.value1 + cur.value2);
                else if (cur.operator.equals("mult"))
                    result = (int)(cur.value1 * cur.value2);
                else {

                }
                Parameter newParm = new Parameter(null, null, result, Integer.MAX_VALUE + 1, null);
                stack.push(newParm);
            } else if (isOperator(s1) && cur.operator == null) {
                cur.operator = s1;
                stack.push(cur);
            } else if (Character.isDigit(s1.charAt(0))) {
                if (cur.parameter1 != null) {
                    cur.value1 = Integer.parseInt(s1);
                } else if (cur.parameter2 != null) {
                    cur.value2 = Integer.parseInt(s1);
                }
            } else {
                if (cur.parameter1 != null) {
                    cur.parameter2 = s1;
                } else {
                    cur.parameter1 = s1;
                }
            }

            stack.push(cur);
        }
        return 0;
    }

    public boolean isOperator(String s) {
        return s.indexOf("add") >= 0 || s.indexOf("add") >= 0 || s.indexOf("mult") >= 0;
    }

    class Parameter {
        String parameter1;
        String parameter2;
        long value1;
        long value2;
        String operator;
        public Parameter(String parameter1, String parameter2, long value1, long value2, String operator) {
            this.parameter1 = parameter1;
            this.parameter2 = parameter2;
            this.value1 = value1;
            this.value2 = value2;
            this.operator = operator;
        }
    }

}
