package graph2.graphpojo;

import java.util.HashSet;
import java.util.Set;

// 图的节点
public class Node {
    public int value;
    public int in;
    public int out;
    // 我现在也不清楚能不能使用List来存放邻接点和邻接边
    // 在标准情况下List完全能够胜任任务，但是如果数据出现错误那么List内就会出现重复内容，选取Set来存放容错更高
    public Set<Node> nodeSet;
    public Set<Edge> edgeSet;

    public Node(int val) {
        this.value = val;
        this.in = 0;
        this.out = 0;
        this.nodeSet = new HashSet<>();
        this.edgeSet = new HashSet<>();
    }
}
