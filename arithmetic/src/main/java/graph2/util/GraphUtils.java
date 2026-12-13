package graph2.util;

import graph2.graphpojo.Edge;
import graph2.graphpojo.Graph;
import graph2.graphpojo.Node;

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

    public static Graph transfromToGraph(int[][] matrixGraph) {
        Graph graph = new Graph();
        for (int[] row : matrixGraph) { // 一行一行遍历
            int weight = row[0];
            int from = row[1];
            int to = row[2];

            // 看是graph图里面是否已经有这两个编号的节点了，如果没有就是第一次遇到，就添加进入图的节点哈希表
            if(!graph.nodeMap.containsKey(from)){
                graph.nodeMap.put(from,new Node(from));
            }

            if(!graph.nodeMap.containsKey(to)){
                graph.nodeMap.put(to,new Node(to));
            }

            // 拿到点和边，这个边一定是没有存在过的，当然也可能数据有误
            Node fromNode = graph.nodeMap.get(from);
            Node toNode = graph.nodeMap.get(to);
            Edge newEdge = new Edge(weight,fromNode,toNode);

            graph.edgeSet.add(newEdge); // Set集合不害怕重复

            fromNode.out++;
            toNode.in++;
            fromNode.edgeSet.add(newEdge);
            fromNode.nodeSet.add(toNode);
        }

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

        return transfromToGraph(matrix);
    }

    // bfs
    public static List<Node> bfs(Node start) {
        Queue<Node> queue = new LinkedList<>();
        Set<Node> visited = new  HashSet<>();

        queue.add(start);
        visited.add(start); // 入队列的时候标记该点已经被访问过了，这样确保所有点只进依次队列

        List<Node> result = new ArrayList<>();
        while(!queue.isEmpty()) {
            Node current = queue.poll();
            result.add(current);
            for (Node node : current.nodeSet) {
                if(!visited.contains(node)){
                    queue.add(node);
                    visited.add(node);
                }
            }
        }

        return result;
    }


    // dfs
    public static List<Node> dfs(Node start) {
        Stack<Node> stack = new Stack<>();
        Set<Node> visited = new HashSet<>();
        stack.push(start);
        visited.add(start);
        List<Node> result = new ArrayList<>();
        result.add(start);

        while(!stack.isEmpty()) {
            Node current = stack.pop(); // 同一个节点可能弹出多次，但是进入visited仅异常
            for (Node node : current.nodeSet) {
                if(!visited.contains(node)){
                    stack.push(current);
                    stack.push(node);
                    visited.add(node);
                    result.add(node);
                }
            }
        }

        return result;
    }

    // topological sort（必须是无环的有向图）
    public static List<Node> topologicalSort(Graph graph) {
        // 不断收入入度为0的点，并且收入的时候消除他们影响
        Queue<Node> queue = new LinkedList<>(); // 入度为0的进入队列等待被处理

        Set<Integer> keys = graph.nodeMap.keySet();
        for (Integer key : keys) {
            Node node = graph.nodeMap.get(key);
            if(node.in == 0) {
                queue.add(node);
            }
        }

        List<Node> result = new ArrayList<>();
        while(!queue.isEmpty()) {
            Node current = queue.poll();
            result.add(current);
            // 消除current节点的影响
            for (Node node : current.nodeSet) {
                node.in--;
                if(node.in == 0) {
                    queue.add(node);
                }
            }
        }

        return result;
    }


    // kruskal（无向图生成最小生成树）
    public static List<Edge> kruskal(Graph graph) {
        Set<Edge> edgeSet = graph.edgeSet;
        PriorityQueue<Edge> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(e->e.weight));

        priorityQueue.addAll(edgeSet);

        List<Edge> result = new ArrayList<>();

        Set<Node> visited = new HashSet<>();
        while(!priorityQueue.isEmpty()) {
            //System.out.println("?");
            Edge edge = priorityQueue.poll();
            Node fromNode = edge.from;
            Node toNode = edge.to;

            // 当两个点已经连通就不用再考虑这条边
            if(visited.contains(fromNode) && visited.contains(toNode)) {
                continue;
            }

            // 因为使用的是Set集合存放已经连通的点，所以不用害怕重复添加
            visited.add(fromNode);
            visited.add(toNode);
            result.add(edge);
        }

        return result;
    }

    // prim（无向图生成最小生成树）
    public static List<Edge> prim(Node start) {
        PriorityQueue<Edge> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(e->e.weight));
        priorityQueue.addAll(start.edgeSet);

        Set<Node> visited = new HashSet<>();
        visited.add(start);

        List<Edge> result = new ArrayList<>();

        while(!priorityQueue.isEmpty()) {
            Edge edge = priorityQueue.poll(); // 每次弹出最小权值边
            Node toNode = edge.to;
            if(!visited.contains(toNode)) { // 选择这条边，同时将to节点的邻接边添加进入队列
                result.add(edge);
                visited.add(toNode);
                priorityQueue.addAll(toNode.edgeSet);
            }
        }

        return result;
    }

    // Dijkstra（求最小路径）（没有负环的图）
    public static Map<Node,Integer> dijkstra(Node start) {
        Map<Node,Integer> distanceMap = new HashMap<>();
        distanceMap.put(start,0); // 不存在的就是最短路径为正无穷

        Set<Node> alreadyNodeSet = new HashSet<>(); // 记录已经找到唯一最小路径的
        Node minNode = getMinNode(distanceMap, alreadyNodeSet);
        while(minNode != null) {
            Set<Edge> edgeSet = minNode.edgeSet;
            for(Edge edge : edgeSet) {
                Node toNode = edge.to;
                if(!distanceMap.containsKey(toNode)) { // 无路到有路（从无穷到有具体值）
                    distanceMap.put(toNode,distanceMap.get(minNode)+edge.weight);
                } else { // 可能刷新最小路径长度
                    distanceMap.put(toNode,Math.min(distanceMap.get(toNode),distanceMap.get(minNode)+edge.weight));
                }
            }
            alreadyNodeSet.add(minNode);
            minNode = getMinNode(distanceMap, alreadyNodeSet);
        }


        return distanceMap;
    }
    private static Node getMinNode(Map<Node,Integer> distanceMap,Set<Node> alreadyNodeSet) {
        Node minNode = null;
        int minDistance = Integer.MAX_VALUE;

        Set<Node> nodes = distanceMap.keySet();
        for (Node node: nodes) {
            if(!alreadyNodeSet.contains(node) && distanceMap.get(node) < minDistance) {
                minNode = node;
                minDistance = distanceMap.get(node);
            }
        }

        return minNode;
    }


    // --------------------- 内部测试 ---------------------
    public static void main(String[] args) {
        // ctrl + t ： close all tabs
        // ctrl + m ： extract method

        //testGenerateAndTransForm();
        //testBfs();
        //testDfs();
        //testTopologicalSort();
        //testKruskal();
        //testPrim();
        //testDijkstra();



    }

    private static void testDijkstra() {
        Graph graph = transfromToGraph(generateOriginalGraphData());
        int START_NODE_NUMBER = 1;
        Node start = graph.nodeMap.get(START_NODE_NUMBER);
        Map<Node, Integer> minPathMap = dijkstra(start);
        Set<Node> nodes = minPathMap.keySet();
        for (Node node : nodes) {
            System.out.println(start.value+"(node)"+" minPath to "+ node.value +"(node) need:"+minPathMap.get(node));
        }
    }

    private static void testPrim() {
        List<Edge> minTreeEdges = prim(transfromToGraph(generateOriginalGraphData()).nodeMap.get(1));
        for (Edge edge : minTreeEdges) {
            System.out.println(edge.weight);
        }
    }

    private static void testKruskal() {
        Graph graph = transfromToGraph(generateOriginalGraphData());
        List<Edge> minTreeEdges = kruskal(graph);
        for(Edge edge : minTreeEdges) {
            System.out.println(edge.weight);
        }
    }

    private static void testTopologicalSort() {
        List<Node> nodes = topologicalSort(generateGraphForTopo());
        for (Node node : nodes) {
            System.out.println(node.value);
        }
    }

    private static void testDfs() {
        Graph graph = transfromToGraph(generateOriginalGraphData());
        List<Node> dfsNodeList = dfs(graph.nodeMap.get(1));
        for(Node dfsNode : dfsNodeList){
            System.out.println(dfsNode.value);
        }
    }

    private static void testBfs() {
        Graph graph = transfromToGraph(generateOriginalGraphData());
        List<Node> bfsNodeList = bfs(graph.nodeMap.get(1));
        for(Node node : bfsNodeList){
            System.out.println(node.value);
        }
    }

    private static void testGenerateAndTransForm() {
        Graph graph = transfromToGraph(generateOriginalGraphData());
        PriorityQueue<Edge> queue = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        queue.addAll(graph.edgeSet);
        while (!queue.isEmpty()) {
            System.out.println(queue.poll().weight);
        }
    }
}
