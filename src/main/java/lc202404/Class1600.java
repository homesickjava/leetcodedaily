package lc202404;

import common.MultiTreeNode;

import java.util.*;

class ThroneInheritance {

     public static void main(String[] args) {
         ThroneInheritance t = new ThroneInheritance("king");
         t.birth("king","andy");
         t.birth("king","bob");
         t.birth("king","catherine");
         t.birth("andy","matthew");
         t.birth("bob","alex");
         t.birth("bob","asha");
         System.out.println(t.getInheritanceOrder());
         t.death("bob");
         System.out.println(t.getInheritanceOrder());
     }

    MultiTreeNode node = null;
    MultiTreeNode head = null;
    Stack<MultiTreeNode> stack = null;
    public ThroneInheritance(String kingName) {
        node = new MultiTreeNode(kingName);
        stack = new Stack<>();
        head = node;
    }

    public void birth(String parentName, String childName) {
        dfs(node, parentName, childName, "birth");
    }

    public void death(String name) {
        dfs(node, null, name, "death");
    }

    List<String> ans = null;
    public List<String> getInheritanceOrder() {
        ans = new ArrayList<>();
        dfs(node, null, null,"get");
        return ans;
    }

    public void dfs(MultiTreeNode node, String parname,  String name, String oper) {
        if (oper == "birth") {
            if (node.children == null)
                node.children = new ArrayList<>();
            if (node.val == parname) {
                node.children.add(new MultiTreeNode(name));
                return;
            }
        } else if (oper == "death") {
            if (node.val == name) {
                node.death = true;
                return;
            }
        } else {
            if (!node.death) {
                ans.add(node.val);
            }
            if (node.children == null || node.children.isEmpty()) {
                return;
            }
        }
        for (MultiTreeNode c : node.children)
            dfs(c, parname, name, oper);
    }


    class MultiTreeNode {
        public String val;
        public List<MultiTreeNode> children;
        boolean death;

        public MultiTreeNode() {}

        public MultiTreeNode(String _val) {
            val = _val;
        }

        public MultiTreeNode(String _val, List<MultiTreeNode> _children) {
            val = _val;
            children = _children;
        }
    }
}

