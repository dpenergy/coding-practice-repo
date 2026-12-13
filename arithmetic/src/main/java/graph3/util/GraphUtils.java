package graph3.util;

import graph3.pojo.Edge;
import graph3.pojo.Graph;
import graph3.pojo.Node;

import java.util.*;

public class GraphUtils {
    /**
     * 二维数组[n][3](权值，起点序号，终点序号)描述一张图的所有边，这里生成无向图
     */
    public static int[][] generateOriginalGraphData() {
        int[][] graph = new int[18][3];
        graph[0][0] = 1;        graph[1][0] = 2;        graph[2][0] = 3;
        graph[0][1] = 1;        graph[1][1] = 1;        graph[2][1] = 1;
        graph[0][2] = 5;        graph[1][2] = 3;        graph[2][2] = 4;

        graph[3][0] = 4;        graph[4][0] = 5;        graph[5][0] = 6;
        graph[3][1] = 3;        graph[4][1] = 2;        graph[5][1] = 2;
        graph[3][2] = 4;        graph[4][2] = 3;        graph[5][2] = 5;

        graph[6][0] = 7;        graph[7][0] = 8;        graph[8][0] = 9;
        graph[6][1] = 5;        graph[7][1] = 3;        graph[8][1] = 6;
        graph[6][2] = 7;        graph[7][2] = 7;        graph[8][2] = 7;

        graph[9][0] = 1;        graph[10][0] = 2;       graph[11][0] = 3;
        graph[9][1] = 5;        graph[10][1] = 3;       graph[11][1] = 4;
        graph[9][2] = 1;        graph[10][2] = 1;       graph[11][2] = 1;

        graph[12][0] = 4;       graph[13][0] = 5;       graph[14][0] = 6;
        graph[12][1] = 4;       graph[13][1] = 3;       graph[14][1] = 5;
        graph[12][2] = 3;       graph[13][2] = 2;       graph[14][2] = 2;

        graph[15][0] = 7;       graph[16][0] = 8;       graph[17][0] = 9;
        graph[15][1] = 7;       graph[16][1] = 7;       graph[17][1] = 7;
        graph[15][2] = 5;       graph[16][2] = 3;       graph[17][2] = 6;

        return graph;
    }

    public static Graph generateGraphForTopo() {
        // 之间搞一个二维数组表示图，然后交给转换函数就行了
        int[][] matrix = new int[5][3];
        matrix[0][0] = 1;         matrix[0][1] = 1;         matrix[0][2] = 2;
        matrix[1][0] = 1;         matrix[1][1] = 2;         matrix[1][2] = 3;
        matrix[2][0] = 1;         matrix[2][1] = 3;         matrix[2][2] = 4;
        matrix[3][0] = 1;         matrix[3][1] = 2;         matrix[3][2] = 4;
        matrix[4][0] = 1;         matrix[4][1] = 5;         matrix[4][2] = 4;

        return matrixToGraph(matrix);
    }

    public static Graph matrixToGraph(int[][] matrix) {
        Graph graph = new Graph();

        for (int row = 0; row < matrix.length; row++) { // 每一行
            int weight = matrix[row][0];
            int from = matrix[row][1];
            int to = matrix[row][2];

            // 判断from和to节点是否已经收录入图中，如果为收入就添入
            if(!graph.nodeMap.containsKey(from)) {
                graph.nodeMap.put(from,new Node(from));
            }
            if(!graph.nodeMap.containsKey(to)) {
                graph.nodeMap.put(to,new Node(to));
            }

            Node fromNode = graph.nodeMap.get(from);
            Node toNode = graph.nodeMap.get(to);
            Edge edge = new Edge(weight,fromNode,toNode);

            graph.edgeSet.add(edge);
            fromNode.out++;
            toNode.in++;
            fromNode.edgeSet.add(edge);
            fromNode.nodeSet.add(toNode);
        }

        return graph;
    }

    // dfs
    public static List<Node> dfs(Node start) {
        Stack<Node> stack = new Stack<>(); // 这里使用栈，直接模拟了递归过程，所以不用递归了，代码简洁了许多
        Set<Node> visited = new HashSet<>();
        List<Node> result = new ArrayList<>();

        stack.push(start); // 在dfs中一个节点有多次出栈和进栈，所以在第一次进栈是标记已处理过
        visited.add(start);
        result.add(start);

        while (!stack.isEmpty()) {
            Node current = stack.pop();
            for (Node node : current.nodeSet) {
                if (!visited.contains(node)) {
                    stack.push(current);
                    stack.push(node);
                    visited.add(node);
                    result.add(node);
                }
            }
        }

        return result;
    }

    // bfs
    public static List<Node> bfs(Node start) {
        Queue<Node> queue = new LinkedList<>();
        Set<Node> visited = new HashSet<>();
        List<Node> result = new ArrayList<>();

        queue.add(start); // 一个入队的还未被处理的节点可能被其它节点邻接，导致重复入队，所以入队就要标记改节点已经被visited
        visited.add(start);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            result.add(current);
            for (Node node : current.nodeSet) {
                if (!visited.contains(node)) {
                    queue.add(node);
                    visited.add(node);
                }
            }
        }

        return result;
    }


    // prim(通过点，将所有边都添加到优先级队列里面，关键在于只需要直到点就能在过程中将所有的边考虑进来)，相比与k算法它是上来就直到所有的边就直接使用
    // 不知道图的全貌，只直到一个点就用p算来来处理最小生成树，过程中收入所有的边
    // 直到图的所有边直接使用k算法秒杀最小生成树
    public static List<Edge> prim(Node start) {
        List<Edge> result = new ArrayList<>();
        Set<Node> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(edge -> edge.weight));

        pq.addAll(start.edgeSet);
        visited.add(start);

        while (!pq.isEmpty()) {
            Edge minEdge = pq.poll();
            Node toNode = minEdge.to; // 所有边的fromNode都是抵达过的
            if(!visited.contains(toNode)) {
                visited.add(toNode);
                pq.addAll(toNode.edgeSet); // 过程中将所有的边都考虑进来
                result.add(minEdge);
            }
        }

        return result;
    }

    // kruskal
    public static List<Edge> kruskal(Graph graph) {
        // 优先级队列需要提供一个比较器，用lamda表达式或者这个都可以
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        pq.addAll(graph.edgeSet);
        Set<Node> visited = new HashSet<>();
        List<Edge> result = new ArrayList<>();

        while(!pq.isEmpty()) {
            Edge edge = pq.poll();
            Node from = edge.from;
            Node to = edge.to;
            if(visited.contains(from) && visited.contains(to)) { // 同时包含两个点说明已经连通，改边无效
                continue;
            }

            result.add(edge);
            visited.add(from); // 这里可能重复添加，但是set自动去重所以没有问题
            visited.add(to);
        }

        return result;
    }

    // 拓扑排序
    public static List<Node> topologicalSort(Graph graph) {
        List<Node> result = new ArrayList<>();
        Queue<Node> queue = new LinkedList<>();

        for (Integer key : graph.nodeMap.keySet()) {
            Node node = graph.nodeMap.get(key);
            if(node.in == 0) {
                queue.add(node); // 统一在出队列的时候处理结果
            }
        }

        while (!queue.isEmpty()) { // 消除入度为0的点的影响
            Node current = queue.poll();
            result.add(current);
            for (Node node : current.nodeSet) {
                node.in--;
                if(node.in == 0) {
                    queue.add(node);
                }
            }
        }

        return result;
    }

    // Dijkstra
    public static Map<Node,Integer> dijkstra(Node start) {
        Map<Node,Integer> distanceMap = new HashMap<>();
        Set<Node> determinedNode = new HashSet<>();
        distanceMap.put(start,0); // 不存在记录就表示还没有通路，最小路径就是正无穷
        // 每次选取距离Map中最小的点，处理它的所有边，如果出现了抵达周围边的更小路径就刷新路径，这样这个点的路径就已经确定了，当所有节点的最小路径都被确定就不能在获取到最小节点了，就停止循环了
        Node minNode = getMinNode(distanceMap,determinedNode);
        while(minNode != null) {
            for (Edge edge : minNode.edgeSet) {
                Node toNode  = edge.to;
                if(!distanceMap.containsKey(toNode)) { // 没有通路
                    distanceMap.put(toNode,edge.weight+distanceMap.get(minNode));
                } else {
                    distanceMap.put(toNode,Math.min(distanceMap.get(toNode),distanceMap.get(minNode)+edge.weight));
                }
            }

            determinedNode.add(minNode);
            minNode = getMinNode(distanceMap,determinedNode);
        }

        return distanceMap;
    }
    private static Node getMinNode(Map<Node,Integer> distanceMap,Set<Node> determinedNode) {
        Node minNode = null;
        int minDistance = Integer.MAX_VALUE;
        Set<Node> nodes = distanceMap.keySet();

        for (Node node : nodes) {
            int distance = distanceMap.get(node);
            if (!determinedNode.contains(node) && distance < minDistance) {
                minNode = node;
                minDistance = distance;
            }
        }

        return minNode;
    }


    // ------------------ 内部测试 ------------------
    public static void main(String[] args) {
        //testMatrixToGraph();

        //testDfs();

        //testBfs();

        //testKruskal();

        //testPrim();

        //testTopologicalSort();

        testDijkstra();
    }

    private static void testDijkstra() {
        Node start = matrixToGraph(generateOriginalGraphData()).nodeMap.get(1);
        Map<Node, Integer> distanceMap = dijkstra(start);
        Set<Node> nodes = distanceMap.keySet();

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(node -> node.value));
        pq.addAll(nodes);

        while(!pq.isEmpty()) {
            Node node = pq.poll();
            int distance = distanceMap.get(node);
            System.out.println("From "+start.value+" to "+node.value+" min distance is "+distance+".");
        }
    }

    private static void testTopologicalSort() {
        List<Node> nodes = topologicalSort(generateGraphForTopo());
        for (Node node : nodes) {
            System.out.println(node.value);
        }
    }

    private static void testPrim() {
        List<Edge> edgeList = prim(matrixToGraph(generateOriginalGraphData()).nodeMap.get(1));
        for (Edge edge : edgeList) {
            System.out.println(edge.weight);
        }
    }

    private static void testKruskal() {
        List<Edge> edgeList = kruskal(matrixToGraph(generateOriginalGraphData()));
        for (Edge edge : edgeList) {
            System.out.println(edge.weight);
        }
    }

    private static void testBfs() {
        Graph graph = matrixToGraph(generateOriginalGraphData());
        List<Node> bfsNodeList = bfs(graph.nodeMap.get(1));
        for (Node node : bfsNodeList) {
            System.out.println(node.value);
        }
    }

    private static void testDfs() {
        Graph graph = matrixToGraph(generateOriginalGraphData());
        List<Node> dfsNodeList = dfs(graph.nodeMap.get(1));
        for (Node node : dfsNodeList) {
            System.out.println(node.value);
        }
    }

    private static void testMatrixToGraph() {
        Graph graph = matrixToGraph(generateOriginalGraphData());

        Edge[] edgeArray = graph.edgeSet.toArray(new Edge[0]);
        Arrays.sort(edgeArray, Comparator.comparingInt(e->e.weight));

        for (Edge edge : edgeArray) {
            System.out.println(edge.weight);
        }
    }

}
