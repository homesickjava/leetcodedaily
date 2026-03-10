package jisuanzhihun;


import common.TreeNode;

import java.util.*;
import java.util.stream.Collectors;

public class Class106 {


    public static void main(String[] args) {
        int inorder[] = {2,1}, postorder[] = {2,1};
        TreeNode head = buildTree(inorder, postorder);
        System.out.println(head);
    }

    public static TreeNode buildTree2(int[] inorder, int[] postorder) {
        int N = inorder.length;
        if (N == 0) return null;
        if (N == 1) return new TreeNode(postorder[0]);
        Map<Integer, Integer> inMap = new TreeMap<>();
        for (int i = 0; i < N; i++) {
            inMap.put(inorder[i], i);
        }
        return help(inorder, postorder, 0, N - 1, 0, N - 1, inMap);
    }


    public static TreeNode help(int[] inorder, int[] postorder,
                                int inLeft, int inRight, int postLeft, int postRight,
                                Map<Integer, Integer> inMap) {
        TreeNode head = new TreeNode(postorder[postRight]);
        int headidx = inMap.get(head.val);
        int inLL = inLeft, inLR = headidx - 1;
        int inRL = headidx + 1, inRR = inRight;
        int postLL = postLeft, postLR = inLR - inLL + postLL;
        int postRL = postLR + 1, postRR = postRight - 1;
        if (inLR >= inLL && postLR >= postLL) {
            head.left = help(inorder, postorder, inLL, inLR, postLL, postLR, inMap);
        }
        if (inRR >= inRL && postRR >= postRL ) {
            head.right = help(inorder, postorder, inRL, inRR, postRL, postRR, inMap);
        }
        return head;
    }









    public static TreeNode buildTree(int[] inorder, int[] postorder) {
        if (postorder == null || inorder == null) return null;
        int N = postorder.length;
        if (N == 0) return null;
        if (N == 1) return new TreeNode(postorder[0]);
        List<Integer> poslist = Arrays.stream(postorder).boxed().collect(Collectors.toList());
        List<Integer> inlist = Arrays.stream(inorder).boxed().collect(Collectors.toList());
        TreeNode head = new TreeNode(postorder[N - 1]);
        TreeSet<Integer> set = new TreeSet<>();
        set.add(head.val);

        Map<Integer, Integer> posMap = new TreeMap<>();
        Map<Integer, Integer> inMap = new TreeMap<>();
        for (int i = 0; i < N; i++) {
            posMap.put(postorder[i], i);
            inMap.put(inorder[i], i);
        }
        leftTree2(poslist, inlist, head, set,
                0, N - 1, 0, N - 1, inMap.get(postorder[N - 1]),
                posMap, inMap);
        return head;
    }

    public static TreeNode leftTree2(List<Integer> prelist, List<Integer> inlist, TreeNode head, TreeSet set,
                                     int postLeft, int postRight, int inLeft, int inRight, int pIndex,
                                     Map<Integer, Integer> posMap, Map<Integer, Integer> inMap) {
        int N = prelist.size();
        if (set.size() == N)
            return head;
        int lin = inLeft;
        int rin = pIndex - 1;
        int Lin = pIndex + 1;
        int Rin = inRight;

        int l = postLeft;
        int r = pIndex - 1 - inLeft + postLeft;
        int L = pIndex - inLeft + postLeft;
        int R = postRight - 1;
        List<Integer> postSubLeft = null, inSubLeft = null, postSubRight = null, inSubRight = null;
        if (r + 1 > l && rin + 1 > lin) {
            postSubLeft = prelist.subList(l, r + 1);
            inSubLeft = inlist.subList(lin, rin + 1);
        }
        if (R + 1 > L && Rin + 1 > Lin) {
            postSubRight = prelist.subList(L, R + 1);
            inSubRight = inlist.subList(Lin, Rin + 1);
        }

        if (postSubLeft != null && inSubLeft != null) {
            for (int i = postSubLeft.size() - 1; i >= 0; i--) {
                if (inSubLeft.contains(postSubLeft.get(i))) {
                    head.left = new TreeNode(postSubLeft.get(i));
                    int newPIndex = inMap.get(head.left.val);
                    set.add(head.left.val);
                    leftTree2(prelist, inlist, head.left, set,
                            l, r, lin, rin, newPIndex,
                            posMap, inMap);
                    break;
                }
            }
        }

        if (postSubRight != null && inSubRight != null) {
            for (int i = postSubRight.size() - 1; i >= 0; i--) {
                if (inSubRight.contains(postSubRight.get(i))) {
                    head.right = new TreeNode(postSubRight.get(i));
                    int newPIndex = inMap.get(head.right.val);
                    set.add(head.right.val);
                    leftTree2(prelist, inlist, head.right, set,
                            L, R, Lin, Rin, newPIndex,
                            posMap, inMap);
                    break;
                }
            }
        }

        return head;
    }



}
