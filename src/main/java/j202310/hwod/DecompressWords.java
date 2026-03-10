package j202310.hwod;

import java.util.Stack;

/**
 * 解压报文，输入一个压缩后的报文，返回解压后的原始报文
 * 压缩规则 n[str] 括号内表示压缩的内容 n表示重复次数
 * 如：3[m2[c]] 输出mccmccmcc
 * 10[k]2[mn3[j2[op]]] 输出 kkkkkkkkkkmnjopopjopopjopopmnjopopjopopjopop
 */
public class DecompressWords {

    /*
    public static void main(String[] args) {
        System.out.println(proc("tm10[k]2[mn3[j2[op]]]", 1, new StringBuilder()));
    }

    static StringBuilder ans = new StringBuilder();

    public static String proc(String word, int counts, StringBuilder sb) {
        char[] arr = word.toCharArray();
        StringBuilder times = new StringBuilder();
        int timesInt = 0;
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            if (Character.isLetter(arr[i])) {
                if (stack.isEmpty())
                    ans.append(arr[i]);
                else
                    sb.append(arr[i]);
            }
            else if (Character.isDigit(arr[i])) {
                times.append(arr[i]);
            } else if (arr[i] == '[') {
                timesInt = Integer.parseInt(times.toString());
                times.delete(0, times.length());
                stack.add(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    ans.append(word.repeat(timesInt));
                } else {
                    sb.append(proc(word.repeat(timesInt), 1, new StringBuilder()));
                }
            }
        }
        return ans.toString();
    }
    */
}
