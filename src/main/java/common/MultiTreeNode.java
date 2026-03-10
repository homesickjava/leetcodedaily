package common;

import java.util.List;

public class MultiTreeNode {
    public int val;
    public List<MultiTreeNode> children;

    public MultiTreeNode() {}

    public MultiTreeNode(int _val) {
        val = _val;
    }

    public MultiTreeNode(int _val, List<MultiTreeNode> _children) {
        val = _val;
        children = _children;
    }
}
