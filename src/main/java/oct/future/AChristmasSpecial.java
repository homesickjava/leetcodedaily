package oct.future;

import javax.swing.*;
import java.util.*;
import java.util.stream.Collectors;

public class AChristmasSpecial {

    public static void main(String[] args) {
        List<Integer> pegDistances = new ArrayList<>();
        pegDistances.add(5);
        pegDistances.add(3);
        List<Integer> gearRadii = new ArrayList<>();
//        gearRadii.add(1);
//        gearRadii.add(2);
//        gearRadii.add(4);
//        gearRadii.add(5);
        List<Integer> ans = gearOrder4(pegDistances, gearRadii, 2);
        for (int k : ans) {
            System.out.println(k);
        }
    }

    public static List<Integer> gearOrder(List<Integer> pegDistances, List<Integer> gearRadii, int gearRatio) {
        int arr[] = new int[gearRadii.size()];
        int arridx = 0;
        for (int i = 0; i < gearRadii.size(); i++) {
            for (int j = 0; j < gearRadii.size(); j++) {
                if (i != j && gearRadii.get(i) == gearRadii.get(j) * gearRatio) {
                    arr[0] = gearRadii.get(i);
                    arr[arr.length - 1] = gearRadii.get(j);
                    break;
                }
            }
        }
        for (int i = 0; i < pegDistances.size(); i++) {
            int gear = arr[arridx++];
            for (int j = 0; j < gearRadii.size() && arridx > 0 && arridx < arr.length - 1; j++) {
                if (gearRadii.get(j) == pegDistances.get(i) - gear) {
                    arr[arridx] = gearRadii.get(j);
                }
            }
        }
        List<Integer> intList= Arrays.stream(arr).boxed().collect(Collectors.toList());
        return intList;
    }



    public static List<Integer> gearOrder2(List<Integer> pegDistances, List<Integer> gearRadii, int gearRatio) {
        int arr[] = new int[pegDistances.size() + 1];
        int arridx = 0;
        for (int i = 0; i < gearRadii.size(); i++) {
            for (int j = 0; j < gearRadii.size(); j++) {
                if (i != j && gearRadii.get(i) == gearRadii.get(j) * gearRatio) {
                    arr[0] = gearRadii.get(i);
                    arr[arr.length - 1] = gearRadii.get(j);
                    break;
                }
            }
        }
        for (int i = 0; i < pegDistances.size(); i++) {
            int gear = arr[arridx++];
            for (int j = 0; j < gearRadii.size() && arridx > 0 && arridx < arr.length - 1; j++) {
                if (gearRadii.get(j) == pegDistances.get(i) - gear) {
                    arr[arridx] = gearRadii.get(j);
                }
            }
        }
        List<Integer> intList= Arrays.stream(arr).boxed().collect(Collectors.toList());
        return intList;
    }


    public static List<Integer> gearOrder3(List<Integer> pegDistances, List<Integer> gearRadii, int gearRatio) {
        int arr[] = new int[pegDistances.size() + 1];
        int arridx = 0;
        for (int i = 0; i < pegDistances.size(); i++) {
            for (int j = 0; j < gearRadii.size(); j++) {
                int res = pegDistances.get(i) - gearRadii.get(j);
                if (!gearRadii.contains(res) && res > 0) {
                    gearRadii.add(res);
                }
            }
        }
        outer:
        for (int i = 0; i < gearRadii.size(); i++) {
            for (int j = 0; j < gearRadii.size(); j++) {
                if (i != j && gearRadii.get(i) == gearRadii.get(j) * gearRatio) {
                    if (gearRadii.contains(pegDistances.get(0) - gearRadii.get(i))) {
                        arr[0] = gearRadii.get(i);
                        arr[arr.length - 1] = gearRadii.get(j);
                        break outer;
                    }
                }
            }
        }
        for (int i = 0; i < pegDistances.size(); i++) {
            int gear = arr[arridx++];
            for (int j = 0; j < gearRadii.size() && arridx > 0 && arridx < arr.length - 1; j++) {
                if (gearRadii.get(j) == pegDistances.get(i) - gear) {
                    arr[arridx] = gearRadii.get(j);
                }
            }
        }
        List<Integer> intList= Arrays.stream(arr).boxed().collect(Collectors.toList());
        return intList;
    }


    public static List<Integer> gearOrder4(List<Integer> pegDistances, List<Integer> gearRadii, int gearRatio) {
        int p = pegDistances.size();
        int max = 0;
        for (int k : pegDistances) {
            max = Math.max(max, k);
        }
        for (int i = 1; i < max; i++) {
            for (int j = 0; j < pegDistances.size(); j++) {
                int num1 = i;
                int num2 = pegDistances.get(j) - num1;
                gearRadii.add(num1);
                gearRadii.add(num2);
                for (int k = 0; k < pegDistances.size(); k++) {
                    if (k != j) {
                        int pegk = pegDistances.get(k);
                        if (num1 < pegk) {
                            int res = pegk - num1;
                            if (num2 == res * gearRatio) {
                                gearRadii.add(res);
                            }
                        } else if (num2 < pegk){
                            int res = pegk - num2;
                            if (num1 == res * gearRatio) {
                                gearRadii.add(res);
                            }
                        }
                    }
                }
                if (gearRadii.size() == p + 1) {
                    return gearOrder(pegDistances, gearRadii, gearRatio);
                } else {
                    gearRadii.clear();
                }
            }
        }
        return null;
    }


    public static List<Integer> gearOrder5(List<Integer> pegDistances, List<Integer> gearRadii, int gearRatio) {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int k : pegDistances) {
            max = Math.max(max, k);
            min = Math.min(min, k);
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i < min; i++) {
            list.add(i);
            for (int j = 0; j < pegDistances.size(); j++) {
                int res = pegDistances.get(j) - i;
                list.add(res);
            }

            for (int j = 0; j < list.size(); j++) {
                for (int k = 0; k < list.size(); k++) {

                }
            }
        }
        return null;
    }

}
