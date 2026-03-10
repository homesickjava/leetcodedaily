package august.daily;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Class640 {

    public static void main(String[] args) {
        String s[] = "-99-x".split("-");
        System.out.println(solveEquation("1-x+x-x+x+2x=-99-x+x-x+x"));
    }


    public static String solveEquation(String equation) {
        String opr[] = equation.split("=");
        int n = opr.length;
        int xparam[] = new int[n];
        int var[] = new int[n];
        List<List<String>> variables[] = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            variables[i] = new ArrayList<>();
        }
        for (int j = 0; j < opr.length; j++) {
            String add[] = opr[j].split("[+]");
            BigDecimal bd = new BigDecimal(0);
            variables[j].add(new ArrayList<>());
            variables[j].add(new ArrayList<>());
            for (int k = 0; k < add.length; k++) {
                if (add[k].indexOf("-") == -1) {
                    if (add[k].indexOf("x") >= 0) {
                        variables[j].get(0).add(add[k]);
                    } else {
                        bd = bd.add(new BigDecimal(add[k]));
                    }
                } else {
                    String sub[] = add[k].split("-");
                    int beginidx = 0;
                    if (sub[0].equals("")) {
                        if (sub[1].indexOf("x") >= 0) {
                            variables[j].get(1).add(sub[1]);
                        } else {
                            bd = bd.subtract(new BigDecimal(sub[1]));
                        }
                        beginidx = 2;
                    } else {
                        if (sub[beginidx].indexOf("x") >= 0) {
                            variables[j].get(0).add(sub[beginidx]);
                        } else {
                            bd = bd.add(new BigDecimal(sub[beginidx]));
                        }
                        ++beginidx;
                    }
                    for (int i = beginidx; i < sub.length; i++) {
                        if (sub[i].indexOf("x") >= 0) {
                            variables[j].get(1).add(sub[i]);
                        } else {
                            bd = bd.subtract(new BigDecimal(sub[i]));
                        }
                    }
                }
            }
            if (variables[j].get(0).size() > 0) {
                for (String s : variables[j].get(0)) {
                    if (s.equals("x")) {
                        xparam[j] += 1;
                    } else {
                        xparam[j] += Integer.parseInt(s.substring(0, s.length() - 1));
                    }
                }
            }
            if (variables[j].get(1).size() > 0) {
                for (String s : variables[j].get(1)) {
                    if (s.equals("x")) {
                        xparam[j] -= 1;
                    } else {
                        xparam[j] -= Integer.parseInt(s.substring(0, s.length() - 1));
                    }
                }
            }
            var[j] = bd.intValue();
        }
        int xval = xparam[0] - xparam[1];
        int cons = var[1] - var[0];
        if (xval == 0 && cons == 0) {
            return "Infinite solutions";
        }
        if (xval == 0) {
            return "No solution";
        }
        return "x="+(cons/xval);
    }


}
