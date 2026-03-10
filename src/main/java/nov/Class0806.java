package nov;

import java.util.ArrayList;
import java.util.List;

public class Class0806 {

    public static void main(String[] args) {
        Class0806 obj = new Class0806();
        List<Integer> A = new ArrayList<>();
        List<Integer> B = new ArrayList<>();
        List<Integer> C = new ArrayList<>();
        A.add(3);
        A.add(2);
        A.add(1);
        A.add(0);
        obj.hanota(A, B, C);
        for (int k : C)
            System.out.println(k);
    }

    public void hanota(List<Integer> A, List<Integer> B, List<Integer> C) {
        fromToTo(A.size(), A, B, C);
    }

    public void fromToTo(int size, List<Integer> start, List<Integer> auxiliary, List<Integer> target) {
        if (size == 1) {
            target.add(start.remove(start.size()-1));
            return;
        }
        fromToTo(size - 1, start, target, auxiliary); // fromToMid(n - 1)
        target.add(start.remove(start.size() - 1));
        fromToTo(size - 1, auxiliary, start, target);
    }

    //size 需要移动的盘子的数量
    //start 起始的柱子
    //auxiliary 辅助柱子
    //target 目标柱子
    public void movePlant(int size,List<Integer> start,List<Integer> auxiliary,List<Integer> target){
        //当只剩一个盘子时，直接将它从第一个柱子移动到第三个柱子
        if(size == 1){
            target.add(start.remove(start.size()-1));
            return;
        }
        //首先将 n-1 个盘子，从第一个柱子移动到第二个柱子
        movePlant(size - 1,start,target,auxiliary);
        //然后将最后一个盘子移动到第三个柱子上
        target.add(start.remove(start.size()-1));
        //最后将第二个柱子上的 n-1 个盘子，移动到第三个柱子上
        movePlant(size - 1,auxiliary,start,target);

    }

    public void leftToRight(List<Integer> A, List<Integer> B, List<Integer> C) {
        if (A.size() == 1) {
            C.add(A.remove(0));
            return;
        }
        if (A.size() == 0)
            return;
        C.add(A.remove(A.size() - 1));
        leftToMid(A, B, C);
        midToRight(A, B, C);
    }

    public void leftToMid(List<Integer> A, List<Integer> B, List<Integer> C) {
        if (A.size() == 1) {
            B.add(A.remove(0));
            return;
        }
        if (A.size() == 0)
            return;
        B.add(A.remove(A.size() - 1));
        leftToRight(A, B, C);
        rightToMid(A, B, C);
    }

    public void midToRight(List<Integer> A, List<Integer> B, List<Integer> C) {
        if (B.size() == 1) {
            C.add(B.remove(0));
            return;
        }
        if (B.size() == 0)
            return;
        C.add(B.remove(B.size() - 1));
        midToLeft(A, B, C);
        leftToRight(A, B, C);
    }

    public void midToLeft(List<Integer> A, List<Integer> B, List<Integer> C) {
        if (B.size() == 1) {
            A.add(B.remove(0));
            return;
        }
        if (B.size() == 0)
            return;
        A.add(B.remove(B.size() - 1));
        midToRight(A, B, C);
        rightToLeft(A, B, C);
    }

    public void rightToLeft(List<Integer> A, List<Integer> B, List<Integer> C) {
        if (C.size() == 1) {
            A.add(C.remove(0));
            return;
        }
        if (C.size() == 0)
            return;
        A.add(C.remove(C.size() - 1));
        rightToMid(A, B, C);
        midToLeft(A, B, C);
    }

    public void rightToMid(List<Integer> A, List<Integer> B, List<Integer> C) {
        if (C.size() == 1) {
            B.add(C.remove(0));
            return;
        }
        if (C.size() == 0)
            return;
        B.add(C.remove(C.size() - 1));
        rightToLeft(A, B, C);
        leftToMid(A, B, C);
    }
}
