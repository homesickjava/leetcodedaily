package jisuanzhihun;

import common.TreeNode;

import java.util.*;
import java.util.stream.Collectors;

public class Class105 {

    public static void main(String[] args) {
        int preorder[] = {3,9,20,15,7}, inorder[] = {9,3,15,20,7};
        TreeNode head = buildTree2(preorder, inorder);
        System.out.println(head);
    }

    //============================最优解法========================================================
    public static TreeNode buildTree2(int[] preorder, int[] inorder) {
        int N = preorder.length;
        if (N == 0) return null;
        if (N == 1) return new TreeNode(preorder[0]);
        Map<Integer, Integer> inMap = new TreeMap<>();
        for (int i = 0; i < N; i++) {
            inMap.put(inorder[i], i);
        }
        return help(preorder, inorder, 0, N - 1, 0, N - 1, inMap);
    }

    public static TreeNode help(int[] preorder, int[] inorder,
                                int preLeft, int preRight, int inLeft, int inRight,
                                Map<Integer, Integer> inMap) {
        TreeNode head = new TreeNode(preorder[preLeft]);
        int headidx = inMap.get(head.val);
        int preLL = preLeft + 1, preLR = headidx - inLeft + preLeft;
        int preRL = preLR + 1, preRR = preRight;
        int inLL = inLeft, inLR = headidx - 1;
        int inRL = headidx + 1, inRR = inRight;
        if (preLR >= preLL && inLR >= inLL) {
            head.left = help(preorder, inorder, preLL, preLR, inLL, inLR, inMap);
        }
        if (preRR >= preRL && inRR >= inRL) {
            head.right = help(preorder, inorder, preRL, preRR, inRL, inRR, inMap);
        }
        return head;
    }
    //============================最优解法========================================================



    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null) return null;
        int N = preorder.length;
        if (N == 0) return null;
        if (N == 1) return new TreeNode(preorder[0]);
        List<Integer> prelist = Arrays.stream(preorder).boxed().collect(Collectors.toList());
        List<Integer> inlist = Arrays.stream(inorder).boxed().collect(Collectors.toList());
        TreeNode head = new TreeNode(preorder[0]);
        TreeSet<Integer> set = new TreeSet<>();
        set.add(head.val);
        Map<Integer, Integer> preMap = new TreeMap<>();
        Map<Integer, Integer> inMap = new TreeMap<>();
        for (int i = 0; i < N; i++) {
            preMap.put(preorder[i], i);
            inMap.put(inorder[i], i);
        }
        leftTree(prelist, inlist, head, set,
                0, N - 1, 0, N - 1, inMap.get(preorder[0]),
                preMap, inMap);
        return head;
    }

    public static TreeNode leftTree(List<Integer> prelist, List<Integer> inlist, TreeNode head, TreeSet set,
                                     int preLeft, int preRight, int inLeft, int inRight, int pIndex,
                                     Map<Integer, Integer> preMap, Map<Integer, Integer> inMap) {
        int N = prelist.size();
        if ((head.val == prelist.get(N - 1)) || set.size() == N)
            return head;
        int l = preLeft + 1;
        int r = pIndex - inLeft + preLeft;
        int L = pIndex - inLeft + preLeft + 1;
        int R = preRight;

        int lin = inLeft;
        int rin = pIndex - 1;
        int Lin = pIndex + 1;
        int Rin = inRight;
        List<Integer> preSubLeft = null, inSubLeft = null, preSUbRight = null, inSubRight = null;
        //左右子树的元素
        if (r + 1 > l && rin + 1 > lin) {
            preSubLeft = prelist.subList(l, r + 1);
            inSubLeft = inlist.subList(lin, rin + 1);
        }
        if (R + 1 > L && Rin + 1 > Lin) {
            preSUbRight = prelist.subList(L, R + 1);
            inSubRight = inlist.subList(Lin, Rin + 1);
        }
        //寻找左右子树的头结点
        TreeNode leftH = null, rightH = null;
        if (preSubLeft != null && inSubLeft != null) {
            for (int i = 0; i < N; i++) {
                if (inSubLeft.contains(preSubLeft.get(i))) {
                    leftH = new TreeNode(preSubLeft.get(i));
                    set.add(leftH.val);
                    break;
                }
            }
        }
        if (preSUbRight != null && inSubRight != null) {
            for (int i = 0; i < N; i++) {
                if (inSubRight.contains(preSUbRight.get(i))) {
                    rightH = new TreeNode(preSUbRight.get(i));
                    set.add(rightH.val);
                    break;
                }
            }
        }
        head.left = leftH == null ? null : leftTree(prelist, inlist, leftH, set,
                l, r, lin, rin, inMap.get(leftH.val),
                preMap, inMap);
        head.right = rightH == null ? null : leftTree(prelist, inlist, rightH, set,
                L, R, Lin, Rin, inMap.get(rightH.val),
                preMap, inMap);
        return head;
    }


    public static TreeNode leftTree2(List<Integer> prelist, List<Integer> inlist, TreeNode head, TreeSet set,
                                     int preLeft, int preRight, int inLeft, int inRight, int pIndex,
                                     Map<Integer, Integer> preMap, Map<Integer, Integer> inMap) {
        int N = prelist.size();
        if ((head.val == prelist.get(N - 1)) || set.size() == N)
            return head;
        int l = preLeft + 1;
        int r = pIndex - inLeft + preLeft;
        int L = pIndex - inLeft + preLeft + 1;
        int R = preRight;

        int lin = inLeft;
        int rin = pIndex - 1;
        int Lin = pIndex + 1;
        int Rin = inRight;
        List<Integer> preSubLeft = null, inSubLeft = null, preSUbRight = null, inSubRight = null;
        if (r + 1 > l && rin + 1 > lin) {
            preSubLeft = prelist.subList(l, r + 1);
            inSubLeft = inlist.subList(lin, rin + 1);
        }
        if (R + 1 > L && Rin + 1 > Lin) {
            preSUbRight = prelist.subList(L, R + 1);
            inSubRight = inlist.subList(Lin, Rin + 1);
        }
        if (preSubLeft != null && inSubLeft != null) {
            for (int i = 0; i < N; i++) {
                if (inSubLeft.contains(preSubLeft.get(i))) {
                    head.left = new TreeNode(preSubLeft.get(i));
                    int newPIndex = inMap.get(head.left.val);
                    set.add(head.left.val);
                    leftTree2(prelist, inlist, head.left, set,
                            l, r, lin, rin, newPIndex,
                            preMap, inMap);
                    break;
                }
            }
        }
        if (preSUbRight != null && inSubRight != null) {
            for (int i = 0; i < N; i++) {
                if (inSubRight.contains(preSUbRight.get(i))) {
                    head.right = new TreeNode(preSUbRight.get(i));
                    int newPIndex = inMap.get(head.right.val);
                    set.add(head.right.val);
                    leftTree2(prelist, inlist, head.right, set,
                            L, R, Lin, Rin, newPIndex,
                            preMap, inMap);
                    break;
                }
            }
        }
        return head;
    }


}
