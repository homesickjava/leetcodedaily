package oct;


import java.util.Dictionary;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.stream.Stream;

public class Class481 {

    public static void main(String[] args) {
        System.out.println(magicalString(1));
    }

    public static int magicalString(int n) {
        int S[] = new int[]{1,2};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < S.length; i++) {
            sb = new StringBuilder().append(S[i]);
            Queue<Integer> check = new LinkedList<>();
            int iEle = 1;
            if (S[i] == 1) { // 12211
                sb.append(2).append(2);
                check.add(2);
            } else { // 221
                sb.append(2).append(1);
                check.add(2);
            }
            outer:
            while (sb.length() < 100000) {
                int iAdd = sb.length() - 1;
                int getNext = (Integer.parseInt(String.valueOf(sb.charAt(iAdd))) + 1) % 2 == 0 ? 2 : 1;
                int idx = iEle;
                while (idx < sb.length() && !check.isEmpty()) {
                    int num = check.poll();
                    if (idx + num <= sb.length()) {
                        String idxS = sb.substring(idx, idx + num);
                        if (!idxS.equals(String.valueOf(sb.charAt(idx)).repeat(num))) {
                            break outer;
                        }
                        check.add(Integer.parseInt(String.valueOf(sb.charAt(idx++))));
                    }
                }
                if (sb.charAt(iEle) == '1') {
                    sb.append(getNext);
                } else {
                    if (sb.charAt(iAdd) == sb.charAt(iAdd - 1)) {
                        sb.append(String.valueOf(getNext).repeat(2));
                    } else {
                        sb.append(sb.charAt(iAdd)).append(getNext);
                    }
                }

                check.add(Integer.parseInt(String.valueOf(sb.charAt(idx++))));
                iEle++;
            }
        }
        String str = sb.toString().substring(0, n);
        return (int)Stream.of(str).filter(t ->
                str.indexOf('1') >= 0
        ).count();
    }

}
