package graph3.pojo;

import java.util.HashSet;
import java.util.Set;

public class Node {
    public int value;
    public int in;
    public int out;
    public Set<Node> nodeSet;
    public Set<Edge> edgeSet;
    public Node(int value) {
        this.value = value;
        this.in = 0;
        this.out = 0;
        this.nodeSet = new HashSet<Node>();
        this.edgeSet = new HashSet<Edge>();
    }
}
