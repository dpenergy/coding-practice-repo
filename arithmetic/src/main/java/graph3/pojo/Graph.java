package graph3.pojo;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Graph {
    public Map<Integer,Node> nodeMap;
    public Set<Edge> edgeSet;

    public Graph() {
        nodeMap = new HashMap<>();
        edgeSet = new HashSet<>();
    }
}
