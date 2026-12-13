package graph2.graphpojo;

import java.util.*;

public class Graph {
    // 每个点有编号，需要支持通过编号之间查找到点，所以不使用List使用Map
    public Map<Integer,Node> nodeMap;

    // 从理论上来说List和set都可以，但是如果数据不严谨那么List就会出错，但是set却有更高的适应性
    //public List<Edge> edgeList;
    public Set<Edge> edgeSet;

    public Graph() {
        this.nodeMap = new HashMap<>();
        this.edgeSet = new HashSet<>();
    }
}
