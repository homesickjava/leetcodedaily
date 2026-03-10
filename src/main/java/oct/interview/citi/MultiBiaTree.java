package oct.citi;

import common.MultiTreeNode;
import common.TreeNode;
import org.w3c.dom.Node;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


public class MultiBiaTree {

    public static void main(String[] args) {
        MultiTreeNode node = new MultiTreeNode(1);
        List<MultiTreeNode> children = new ArrayList<>();
        MultiTreeNode n2 = new MultiTreeNode(2);
        MultiTreeNode n3 = new MultiTreeNode(3);
        MultiTreeNode n4 = new MultiTreeNode(4);
        children.add(n2);
        children.add(n3);
        children.add(n4);
        node.children = children;
        List<MultiTreeNode> children2 = new ArrayList<>();
        MultiTreeNode n5 = new MultiTreeNode(5);
        MultiTreeNode n6 = new MultiTreeNode(6);
        children2.add(n5);
        children2.add(n6);
        n2.children = children2;
        List<MultiTreeNode> children3 = new ArrayList<>();
        MultiTreeNode n7 = new MultiTreeNode(7);
        MultiTreeNode n8 = new MultiTreeNode(8);
        MultiTreeNode n9 = new MultiTreeNode(9);
        MultiTreeNode n10 = new MultiTreeNode(10);
        children3.add(n7);
        children3.add(n8);
        children3.add(n9);
        children3.add(n10);
        n3.children = children3;
        TreeNode treeNode = encode(node);
        System.out.println(treeNode.val);

        MultiTreeNode mnTree = decode(treeNode);
        System.out.println(mnTree.val);
    }


    public static TreeNode encode(MultiTreeNode node) {
        if (node == null) {
            return null;
        }
        TreeNode treeNode = new TreeNode(node.val);
        treeNode.left = en(node);
        return treeNode;
    }

    public static TreeNode en(MultiTreeNode node) {
        if (node == null) {
            return null;
        }
        TreeNode head = null;
        TreeNode cur = null;
        if (node.children != null) {
            for (MultiTreeNode child : node.children) {
                TreeNode tNode = new TreeNode(child.val);
                if (head == null) {
                    head = tNode;
                } else {
                    cur.right = tNode;
                }
                cur = tNode;
                cur.left = en(child);
            }
            return head;
        }
        return null;
    }

    public static MultiTreeNode decode(TreeNode root) {
        if (root == null) {
            return null;
        }
        MultiTreeNode node = new MultiTreeNode(root.val, de(root.left));
        return node;
    }

    public static List<MultiTreeNode> de(TreeNode node) {
        List<MultiTreeNode> children = new LinkedList<>();
        while (node != null) {
            MultiTreeNode cur = new MultiTreeNode(node.val, de(node.left));
            children.add(cur);
            node = node.right;
        }
        return children;
    }
}
