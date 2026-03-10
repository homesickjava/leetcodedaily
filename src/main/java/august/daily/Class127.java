package august.daily;

import java.util.*;

public class Class127 {

    public static void main(String[] args) {
        Class127 cls = new Class127();
        List<String> list = new ArrayList<>();
        list.add("hot");
        list.add("dot");
        list.add("dog");
//        list.add("lot");
//        list.add("log");
//        list.add("cog");
        System.out.println(cls.ladderLength("hot", "dot", list));
    }

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord)) {
            return 0;
        }
        if (wordList.contains(beginWord) && wordList.contains(endWord) && wordList.size() == 2) {
            return 0;
        }
        Set<String> set = new HashSet<>();
        set.add(beginWord);
        int ans = getNodeCount(beginWord, endWord, wordList, set, 0, 0);
        ans = ans + 2;
        return ans;
    }

    public int getNodeCount(String beginWord, String endWord, List<String> wordList, Set<String> set, int beginIdx, int endIdx) {
        int ans = 0;
        if (diffChar(beginWord, endWord, 0) == 1) {
            ans = 1;
        } else {
            return 0;
        }
        if (endIdx == wordList.size() - 1) {
            return ans;
        }
        if (beginIdx <= endIdx &&
                endIdx < wordList.size() &&
                !set.contains(wordList.get(endIdx))) {
            ans += Math.min(
                    getNodeCount(wordList.get(beginIdx), wordList.get(++endIdx), wordList, set, beginIdx, endIdx),
                    getNodeCount(wordList.get(++beginIdx), wordList.get(endIdx), wordList, set, beginIdx, endIdx)
            );
        }
        return ans;
    }

    public int diffChar(String s1, String s2, int idx) {
        int ans = 0;
        if (s1.charAt(idx) != s2.charAt(idx)) {
            ans = 1;
        }
        return ans + diffChar(s1, s2, ++idx);
    }

    public int ladderLength2(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord)) {
            return 0;
        }
        if (wordList.contains(beginWord) && wordList.contains(endWord) && wordList.size() == 2) {
            return 0;
        }
        Graph graph = buildGraph(beginWord, endWord, wordList);
        if (graph == null) {
            return 0;
        }
        Node0808 head = null;
        for (Node0808 node : graph.nodeMap.values()) {
            if (node.in == 0) {
                head = node;
                break;
            }
        }
        return countGraph(head, endWord);
    }

    int min = 5000;
    public int countGraph(Node0808 graph, String endWord) {
        if (graph.val.equals(endWord)) {
            return 1;
        }
        if (graph.nexts.size() == 0 && !graph.val.equals(endWord)) {
            return 5000;
        }
        for (Node0808 next : graph.nexts) {
            min = Math.min(min, 1 + countGraph(next, endWord));
        }
        return min;
    }

    Graph graph = new Graph();
    Stack<Node0808> stack = new Stack<>();
    public Graph buildGraph(String beginWord, String endWord, List<String> wordList) {
        Node0808 startN = new Node0808(beginWord);
        stack.add(startN);
        boolean flag = false;
        Set<String> set = new HashSet<>();
        set.add(beginWord);
        graph.nodeMap.put(beginWord, startN);
        while (!stack.isEmpty()) {
            startN = stack.pop();
            beginWord = startN.val;
            for (int j = 0; j < wordList.size(); j++) {
                String s = wordList.get(j);
                if (!set.contains(s)) {
                    if (beginWord.length() == s.length()) {
                        int diffcount = 0;
                        for (int i = 0; i < beginWord.length(); i++) {
                            if (beginWord.charAt(i) != s.charAt(i)) {
                                diffcount++;
                            }
                        }
                        if (diffcount == 1) {
                            if (!s.equals(endWord)) {
                                flag = true;
                                Node0808 nextN = new Node0808(s);
                                startN.nexts.add(nextN);
                                startN.out++;
                                nextN.in++;
                                graph.nodeMap.put(s, nextN);
                                set.add(s);
                                stack.add(nextN);
                            } else {
                                if (!flag) {
                                    return null;
                                }
                                Node0808 nextN = new Node0808(endWord);
                                startN.nexts.add(nextN);
                                graph.nodeMap.put(s, nextN);
                                startN.out++;
                                nextN.in++;
                                set.add(endWord);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return graph;
    }
}

class Node0808 {
    String val;
    int in;
    int out;
    List<Node0808> nexts;
    public Node0808(String val) {
        this.val = val;
        this.nexts = new ArrayList<>();
    }
}

class Graph {
    Map<String, Node0808> nodeMap;
    public Graph() {
        this.nodeMap = new HashMap<>();
    }
}

