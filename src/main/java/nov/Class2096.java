package nov;

import common.TreeNode;



public class Class2096 {

    public static void main(String[] args) {
        Class2096 obj = new Class2096();
//        TreeNode node = new TreeNode(7, new TreeNode(5, new TreeNode(1, new TreeNode(3), null), new TreeNode(2, new TreeNode(6), new TreeNode(4))), null);
//        TreeNode node = new TreeNode(3, new TreeNode(1), new TreeNode(2));
        TreeNode node = new TreeNode(1, new TreeNode(2), null);
        System.out.println(obj.getDirections(node, 2, 1));
    }

    public String getDirections(TreeNode root, int startValue, int destValue) {
        TreeNode parent = dfs(root, startValue, destValue);
        int height = dfsPathStart(parent, startValue);
        dfsPathEnd(parent, destValue, new StringBuilder());
        return "U".repeat(height) + se;
    }

    String se = null;
    public int dfsPathStart(TreeNode root, int start) {
        if (root == null) {
            return 100000;
        }
        if (root.val == start) {
            return 0;
        }
        return Math.min(dfsPathStart(root.left, start), dfsPathStart(root.right, start)) + 1;
    }

    public void dfsPathEnd(TreeNode root, int end, StringBuilder endPath) {
        if (root == null) {
            return;
        }
        if (root.val == end) {
            se = endPath.toString();
            return;
        }
        dfsPathEnd(root.left, end, endPath.append("L"));
        endPath.deleteCharAt(endPath.length() - 1);
        dfsPathEnd(root.right, end, endPath.append("R"));
        endPath.deleteCharAt(endPath.length() - 1);
    }

    public TreeNode dfs(TreeNode root, int start, int end) {
        if (root == null || root.val == start || root.val == end) {
            return root;
        }
        TreeNode l = dfs(root.left, start, end);
        TreeNode r = dfs(root.right, start, end);
        if (l != null && r != null) {
            return root;
        } else if (l != null) {
            return l;
        } else if (r != null) {
            return r;
        } else {
            return null;
        }
    }


/*
    class NodeRount {
        TreeNode node;
        String rount;
        public NodeRount(TreeNode node, String s) {
            this.node = node;
            this.rount = s;
        }
    }

    List<TreeNode> preList = new ArrayList<>();
    List<TreeNode> posList = new ArrayList<>();
    TreeNode parent = null;
    public void pre(TreeNode head, int start, int end, boolean f) {
        if (head == null) {
            return;
        }
        if (head.val == start) {
            preList.add(head);
            for (int i = 0; i < preList.size(); i++) {
                TreeNode node = preList.get(i);
                Queue<TreeNode> q = new LinkedList<>();
                q.add(node);
                boolean isP = false;
                while (!q.isEmpty()) {
                    TreeNode c = q.poll();
                    if (c == null) continue;
                    if (c.val == end || (c.left != null && c.left.val == end) || (c.right != null && c.right.val == end)) {
                        isP = true;
                        break;
                    }
                    q.add(c.left);
                    q.add(c.right);
                }
                if (isP) {
                    parent = node;
                }
            }
            return;
        }
        if (head.val == end) {
            f = true;
        }
        if (!(head.left==null && head.right == null))
            preList.add(head);
        pre(head.left, start, end, f);
        pre(head.right, start, end, f);
    }

    public String getDirections3(TreeNode root, int startValue, int destValue) {
        Stack<NodeRount> stack = new Stack<>();
        String ss = null, se = null;
        TreeNode parent = dfs(root, startValue, destValue);
        NodeRount nr = new NodeRount(parent, "");
        stack.add(nr);
        while (!stack.isEmpty()) {
            NodeRount cur = stack.pop();
            if (cur.node != null) {
                if (cur.node.val == startValue) {
                    ss = cur.rount;
                }
                if (cur.node.val == destValue) {
                    se = cur.rount;
                }
                if (ss != null && se != null) {
                    break;
                }
                stack.add(new NodeRount(cur.node.left, cur.rount + "L"));
                stack.add(new NodeRount(cur.node.right, cur.rount + "R"));
            }
        }
        return "U".repeat(ss.length()) + se;
    }

    public String getDirections2(TreeNode root, int startValue, int destValue) {
        TreeNode head = root;
        //寻找start和dest的公共祖先
        pre(head, startValue, destValue, false);
        NodeRount nr = new NodeRount(parent, "");
        Stack<NodeRount> stack = new Stack<>();
        stack.add(nr);
        String s1 = null, s2 = null;
        while (!stack.isEmpty()) {
            NodeRount nodeRount = stack.pop();
            TreeNode node = nodeRount.node;
            String s = nodeRount.rount;
            if (node.val == startValue) {
                s1 = s;
            }
            if (node.val == destValue) {
                s2 = s;
            }
            if (s1 != null && s2 != null) {
                break;
            }
            if (node.left != null) {
                stack.add(new NodeRount(node.left, s + "L"));
            }
            if (node.right != null) {
                stack.add(new NodeRount(node.right, s + "R"));
            }
        }
        if (s1 == null) {
            return s2;
        } else if (s2 == null) {
            return "U".repeat(s1.length());
        } else {
            return "U".repeat(s1.length()) + s2;
        }
    }
*/

}
