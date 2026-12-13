package graph2.graphpojo;

public class Edge {
    public int weight;
    public Node from;
    public Node to;

    public Edge(int weight,Node from, Node to) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }
}
