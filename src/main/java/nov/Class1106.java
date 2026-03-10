package nov;


import java.util.Stack;

public class Class1106 {

    public static void main(String[] args) {
        System.out.println(parseBoolExpr("|(&(t,f,t),!(t))"));
    }


    public static boolean parseBoolExpr(String expression) {
        Stack<Character> stack = new Stack<>();
        boolean ans = false;
        for (int i = 0; i < expression.length(); i++) {
            if (expression.charAt(i) == ',') {
                continue;
            }
            if (expression.charAt(i) == ')') {
                int countF = 0, countT = 0;
                while (stack.peek() != '(') {
                    char c = stack.pop();
                    if (c == 't') {
                        countT++;
                    }
                    if (c == 'f') {
                        countF++;
                    }
                }
                stack.pop();
                char opr = stack.pop();
                switch (opr) {
                    case '&' :
                        if (countF > 0) {
                            ans = false;
                        } else {
                            ans = true;
                        }
                        stack.push(countF == 0 ? 't' : countF > 0 ? 'f' : 't');
                        break;
                    case '|' :
                        stack.push(countT == 0 ? 'f' : countT > 0 ? 't' : 'f');
                        break;
                    case '!' :
                        stack.push(countT > 0 ? 'f' : countF > 0 ? 't' : 'f');
                }
            } else {
                stack.push(expression.charAt(i));
            }
        }
        return stack.pop() == 't' ? true : false;
    }

    public static boolean parseBoolExpr3(String expression) {
        if (expression.length() == 1) {
            if (expression.equals("f")) {
                return false;
            } else if (expression.equals("t")) {
                return true;
            }
        }
        char c = expression.charAt(0);
        if (c == '&' || c == '|' || c == '!') {
            expression = expression.substring(1);
            if (expression.charAt(0) == '(') {
                expression = expression.substring(expression.indexOf("(") + 1, expression.lastIndexOf(")"));
            }
        }
        return parseBoolExpr2(expression, c);
    }

    public static boolean parseBoolExpr2(String expression, char fuhao) {
        if (expression.length() == 1) {
            if (expression.equals("f")) {
                if (fuhao == '!') {
                    return true;
                }
                return false;
            } else if (expression.equals("t")) {
                if (fuhao == '!') {
                    return false;
                }
                return true;
            }
        }
        if (expression.indexOf("true") >= 0) {
            return parseBoolExpr2(expression.replaceAll("true", "t"), fuhao);
        }
        if (expression.indexOf("false") >= 0) {
            return parseBoolExpr2(expression.replaceAll("false", "f"), fuhao);
        }
        boolean ans = false;
        if (expression.indexOf("&") >= 0 || expression.indexOf("!") >= 0 || expression.indexOf("|") >= 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < expression.length(); i++) {
                if (expression.charAt(i) == '&' || expression.charAt(i) == '|' || expression.charAt(i) == '!') {
                    if (expression.charAt(i + 1) == '(') {
                        int start = i + 1 + 1;
                        int end = expression.indexOf(")", start) ;
                        String str = expression.substring(start, end);
                        if (expression.substring(end).indexOf("&") >= 0 || expression.substring(end).indexOf("!") >= 0
                                || expression.substring(end).indexOf("|") >= 0) {
                            sb.append(parseBoolExpr2(str, expression.charAt(i))).append(",");
                        } else {
                            sb.append(parseBoolExpr2(str, expression.charAt(i))).append(expression.substring(end + 1)).append(",");
                            break;
                        }
                    }
                }
            }
            return parseBoolExpr2(sb.substring(0, sb.length() - 1), fuhao);
        } else {
            String items[] = expression.split(",");
            boolean andExpr = true;
            boolean orExpr = false;
            for (String key : items) {
                switch (fuhao) {
                    case '&' :
                        andExpr &= parseBoolExpr2(key, fuhao);
                        ans = andExpr;
                        break;
                    case '|' :
                        orExpr |= parseBoolExpr2(key, fuhao);
                        ans = orExpr;
                        break;
                    case '!' :
                        ans = !parseBoolExpr2(key, fuhao);
                }
            }
        }
        return ans;
    }

}
