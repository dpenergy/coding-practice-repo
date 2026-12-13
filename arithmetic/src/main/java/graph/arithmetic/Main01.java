package graph.arithmetic;

import graph.pojo.Edge;
import graph.pojo.Graph;
import graph.pojo.Node;
import graph.util.GraphUtils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main01 {
    public static void main(String[] args) {
        test();

        // ----------- 测试拓扑排序 -----------
        testTopologicalSort();
    }

    private static void test() {
        Integer[][] matrix = GraphUtils.generateDemoGraph();

        Graph graph = GraphUtils.transformFromMatrix(matrix);

        HashMap<Integer, Node> nodes = graph.nodes;
        System.out.println("点集("+nodes.size()+")");
        Set<Integer> keys = nodes.keySet();
        for (Integer key : keys) {
            System.out.println(nodes.get(key).value);
        }

        System.out.println("\n\n");
        HashSet<Edge> edges = graph.edges;
        System.out.println("边集("+edges.size()+")");
        for (Edge edge : edges) {
            System.out.println(edge.from.value + " -> " + edge.to.value);
        }

        System.out.println("\n\n");
        System.out.println("详细点集");
        for (Integer key : keys) {
            Node node = nodes.get(key);
            System.out.println("value="+node.value+" in="+node.in+" out="+node.out);
        }

        System.out.println("\n\n");
        System.out.println("宽度优先遍历");
        GraphUtils.bfs(graph.nodes.get(1));

        System.out.println("\n\n");
        System.out.println("深度优先遍历");
        GraphUtils.dfs(graph.nodes.get(1));
    }

    private static void testTopologicalSort() {
        List<Node> nodes = GraphUtils.topologicalSort(GraphUtils.generateGraphForTopo());
        for (Node node : nodes) {
            System.out.println(node.value);
        }
    }
}
