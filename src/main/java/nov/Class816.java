package nov;

import java.util.ArrayList;
import java.util.List;

public class Class816 {

    public static void main(String[] args) {
        List<String> list = ambiguousCoordinates("123");
        for (String s : list)
            System.out.println(s);
    }


    public static List<String> ambiguousCoordinates(String s) {
        List<String> list = new ArrayList<>();
        int start = s.indexOf("0");
        int end = s.lastIndexOf("0");
        char arr[] = s.toCharArray();
        int N = arr.length;
        if (start > 0) {
            if (end != N - 1) {
                list.addAll(getWithZero2(s.substring(0, start - 1),
                        "0." + s.substring(start + 1)
                        ));
            }
        } else if (start == 0) {
            list.addAll(getWithZero3(
                    "0." + s.substring(1, end + 1),
                    s.substring(end + 1)
            ));
        }
        else {
            list.addAll(getWithNonZero(s));
        }
        return list;
    }

    public static List<String> getWithZero3(String s1, String s2) {
        List<String> list = new ArrayList<>();
        StringBuilder sb1 = new StringBuilder();
        for (int i = 1; i < s2.length(); i++) {
            sb1.append(s2.substring(0,i)).append(",");
            list.add(sb1.append(s2.substring(i+1)).toString());
            for (int j = i+1; j < s2.length(); j++) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(s2.substring(0, j)).append(".").append(s2.substring(j));
                list.add(sb1.append(sb2).toString());
            }
        }
        return list;
    }

    public static List<String> getWithZero2(String s1, String s2) {
        List<String> list = new ArrayList<>();
        StringBuilder sb1 = new StringBuilder();
        for (int i = 1; i < s1.length(); i++) {
            StringBuilder sb = new StringBuilder();
            sb1.append(s1.substring(0,i)).append(".").append(s1.substring(i));
            sb.append(sb1).append(s2);
            list.add(sb.toString());
        }
        list.add(s1+","+s2);
        return list;
    }

    public static List<String> ambiguousCoordinates2(String s) {
        List<String> list = new ArrayList<>();
        //判断s是不是有多个连续的0
        if (s.indexOf("0") >= 0) {
            list.addAll(getWithZero(s));
        }
        else {
            list.addAll(getWithNonZero(s));
        }
        return list;
    }

    public static List<String> getWithNonZero(String s) {
        List<String> list = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            StringBuilder sb = new StringBuilder(); // 没有小数点的时候
            StringBuilder decimalSb = null; //有小数点的时候
            if (i > 1) {
                int j = i;
                for (int k = 1; k <= j; k++) {
                    decimalSb = new StringBuilder();
                    decimalSb.append(s.substring(0,k)).append(".").append(s.substring(k,j));
                }
            }
            sb.append(s.substring(0, i)).append(",").append(s.substring(i));
            list.add(sb.toString());
            if (decimalSb != null) {
                decimalSb.append(",").append(s.substring(i));
                list.add(decimalSb.toString());
            }
        }
        return list;
    }


    public static List<String> getWithZero(String s) {
        List<String> list = new ArrayList<>();
        int start = s.indexOf("0");
        int end = s.lastIndexOf("0");
        String decimalStr = "0." + s.substring(start + 1, end + 1);
        for (int i = 1; i < s.length() - 1; i++) {
            StringBuilder sb = new StringBuilder(); // 没有小数点的时候
            StringBuilder decimalSb = null; //有小数点的时候
            if (end == s.length() - 1) {
                String InteStr = s.substring(start - 1);
                for (int j = 1; j < start - 1; j++) {
                    StringBuilder ZEROiNlAST = new StringBuilder();
                    ZEROiNlAST.append(InteStr).append(s.substring(0, j)).append(",").append(s.substring(j, start - 1)).append(InteStr);
                    list.add(ZEROiNlAST.toString());
                }
            } else if (start == 0) {
                StringBuilder InteStr  = new StringBuilder();
                InteStr.append("0.").append(s.substring(start + 1, end + 1));
                for (int j = end + 2; j < s.length(); j++) {
                    StringBuilder ZEROiNfIRST  = new StringBuilder();
                    ZEROiNfIRST.append(InteStr).append(s.substring(end + 1, j))
                            .append(",")
                            .append(s.substring(j));
                    list.add(ZEROiNfIRST.toString());
                }
            } else {
                StringBuilder InteStr  = new StringBuilder();
                InteStr.append("0.").append(s.substring(start + 1, end + 1));
                for (int j = end + 2; j < s.length(); j++) {
                    StringBuilder zeroIn  = new StringBuilder();
                    zeroIn.append(InteStr).append(s.substring(end + 1, j))
                            .append(",")
                            .append(s.substring(j));
                    list.add(zeroIn.toString());
                }
            }
            if (i > end + 1) {
                int j = i;
                for (int k = 1; k <= j; k++) {
                    decimalSb = new StringBuilder();
                    decimalSb.append(s.substring(0,k)).append(".").append(s.substring(k,j));
                }
            }
            sb.append(s.substring(0, i)).append(",").append(s.substring(i));
            list.add(sb.toString());
            if (decimalSb != null) {
                decimalSb.append(",").append(s.substring(i));
                list.add(decimalSb.toString());
            }
        }
        return list;
    }


}
