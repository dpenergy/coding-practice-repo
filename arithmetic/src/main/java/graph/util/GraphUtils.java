package graph.util;

import graph.pojo.Edge;
import graph.pojo.Graph;
import graph.pojo.Node;

import java.util.*;

public class GraphUtils {
    /**
     * 二维数组[n][3](权值，起点序号，终点序号)描述一张图的所有边，这里生成无向图
     */
    public static Integer[][] generateDemoGraph() {
        Integer[][] graph = new Integer[18][3];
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
        Integer[][] matrix = new Integer[5][3];
        matrix[0][0] = 1;         matrix[0][1] = 1;         matrix[0][2] = 2;
        matrix[1][0] = 1;         matrix[1][1] = 2;         matrix[1][2] = 3;
        matrix[2][0] = 1;         matrix[2][1] = 3;         matrix[2][2] = 4;
        matrix[3][0] = 1;         matrix[3][1] = 2;         matrix[3][2] = 4;
        matrix[4][0] = 1;         matrix[4][1] = 5;         matrix[4][2] = 4;

        return transformFromMatrix(matrix);
    }

    /**
     * 将矩阵形式的图转换为自定义的图结构
     * @param matrix 二维矩阵[n][3](权值，起点序号，终点序号)形式
     */
    public static Graph transformFromMatrix(Integer[][] matrix) {
        Graph graph = new Graph();
        // 遍历矩阵
        for (Integer[] row : matrix) { // 处理每一个条边
            // 起点和终点序号
            int from = row[1];
            int to = row[2];
            // 图的点集
            if(!graph.nodes.containsKey(from)){
                graph.nodes.put(from,new Node(from));
            }
            if(!graph.nodes.containsKey(to)){
                graph.nodes.put(to,new Node(to));
            }
            Node fromNode = graph.nodes.get(from);
            Node toNode = graph.nodes.get(to);
            Edge newEdge = new Edge(row[0],fromNode,toNode);

            // 图的边集
            graph.edges.add(newEdge);

            // 点的所属边和邻接点以及入度出度
            fromNode.edges.add(newEdge);
            fromNode.nexts.add(toNode);
            fromNode.out++;
            toNode.in++;
        }

        return graph;
    }


    /**
     * 宽度优先遍历（breadth first traversal）（利用队列）
     */
    public static void bfs(Node start) {
        Queue<Node> queue = new LinkedList<>();
        Set<Node> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            Node node = queue.poll();
            System.out.println(node.value);

            List<Node> nexts = node.nexts;
            for (Node next : nexts) {
                if (!visited.contains(next)) { // 没有用过的点才加入队列
                    System.out.println("add:"+next.value);
                    queue.add(next);
                    visited.add(next); // 进入队列就表示已经使用过了
                    // 解释为什么入队列就标记该点已经被使用过了呢？
                    // 入队列后就一定会被弹出然后处理掉，只不过可能还需要多几轮时间弹出前面的内容，如果用处理来判断点是否已经处理过了那么在点进入队列还未被处理的过程中就有可能再次被填入队列中，所以在填入队列的时候就标记该点已经被处理过了
                }
            }
        }
    }


    /**
     * 深度优先遍历（利用栈）
     */
    public static void dfs(Node start) {
        Stack<Node> stack = new Stack<>();
        Set<Node> visited = new HashSet<>();
        System.out.println(start.value); // 压入栈时处理掉该点，因为弹出有多次
        stack.push(start);
        visited.add(start);
        while (!stack.isEmpty()) {
            Node cur = stack.pop();
            List<Node> nexts = cur.nexts;
            for (Node next : nexts) {
                if(!visited.contains(next)){
                    System.out.println(next.value);// 压入栈时处理掉该点，因为弹出可能有多次
                    stack.push(cur);
                    stack.push(next);
                    visited.add(next);
                    break;
                }
            }
        }
    }

    /**
     * 拓扑排序
     * @param graph 必选传递一个有向，无环且存在入度为0的点的图
     */
    public static List<Node> topologicalSort(Graph graph) {
        // 所有点都只进一次出一次队列，不会重复，不用做已使用的判断
        Queue<Node> queue = new LinkedList<>();
        Set<Integer> keys = graph.nodes.keySet();
        for (Integer key : keys) {
            Node node = graph.nodes.get(key);
            if(node.in == 0) {
                queue.add(node);
            }
        }

        List<Node> result = new ArrayList<>();
        while(!queue.isEmpty()) {
            Node node = queue.poll();
            result.add(node);

            // 消除该点的影响
            List<Node> nexts = node.nexts;
            for (Node next : nexts) {
                next.in--;
                if(next.in == 0) {
                    queue.add(next);
                }
            }
        }

        return result;
    }


    /**
     * Kruskal算法生成无向图的最小生成树
     */
    public static List<Edge> kruskal(Graph graph) {
        // 为每一个点创建一个集合
        HashMap<Integer, Node> nodes = graph.nodes;
        Set<Integer> keySet = nodes.keySet();
        for (Integer key : keySet) {
            Node node = nodes.get(key);
            Set<Node> nodeSet = new HashSet<>();
            nodeSet.add(node);
            nodeSetMap.put(node,nodeSet);
        }


        // 创建一个优先队列，按照边的权值排序
        HashSet<Edge> edges = graph.edges;
        PriorityQueue<Edge> queue = new PriorityQueue<>(Comparator.comparingInt((Edge e) -> e.weight));
        queue.addAll(edges);

        List<Edge> result = new ArrayList<>();
        // 一条边一条边进行处理
        while(!queue.isEmpty()) {
            Edge edge = queue.poll();
            //System.out.println("poll:"+edge.weight);

            Node from = edge.from;
            Node to = edge.to;

            // 如果from点和to点还没有连通，他们就不会出现再同一个集合里面
            // 无向图，我们使用的是两条有向边表示的，所以这里只会剩下一条有向边，之后还需要补成无向边
            //System.out.println("is same set: " + isSameSet(from,to));
            if(!isSameSet(from,to)){
                //System.out.println("edge weight: "+edge.weight);
                unionSet(from,to);
                //System.out.println("after is same set: " + isSameSet(from,to));
                result.add(edge);
            }
        }

        // 补边
        List<Edge> oppositeEdges = new ArrayList<>();
        for (Edge edge : result) {
            oppositeEdges.add(new Edge(edge.weight,edge.to,edge.from));
        }

        result.addAll(oppositeEdges);
        return result;
    }
    private static HashMap<Node,Set<Node>> nodeSetMap = new HashMap<>();
    private static boolean isSameSet(Node from, Node to) {
        return nodeSetMap.get(from) == nodeSetMap.get(to);
    }
    private static void unionSet(Node from, Node to) {
        Set<Node> fromSet = nodeSetMap.get(from);
        //System.out.println(fromSet.contains(from));
        Set<Node> toSet = nodeSetMap.get(to);

        // 将toSet中的所有点放到fromSet中，然后修改nodeSetMap中点所属集合的关系
        for (Node node : toSet) {
            fromSet.add(node);
            nodeSetMap.put(node, fromSet);
        }

        //System.out.println(fromSet.contains(to));

        //System.out.println("in unionSet:" + isSameSet(from,to));
    }


    /**
     * prim算法用于生成无向图的最小生成树
     * 算法理解：按点选边
     */
    public static List<Edge> prim(Node start) {
        // 一个优先级队列用于存放边集，即便重复添加进入队列也没有关系因为to节点在点集里面
        PriorityQueue<Edge> queue = new PriorityQueue<>(Comparator.comparingInt((Edge e) -> e.weight));
        Set<Node> visited = new HashSet<>();
        visited.add(start);
        queue.addAll(start.edges);

        List<Edge> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            Edge edge = queue.poll(); // 每次弹出最小权值边
            Node to = edge.to;
            if(!visited.contains(to)){
                visited.add(to);
                queue.addAll(to.edges);
                result.add(edge);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        //List<Edge> minTreeEdges = kruskal(transformFromMatrix(generateDemoGraph()));
        //
        //System.out.println("\n\n");
        //
        //for (Edge edge : minTreeEdges) {
        //    System.out.println("min tree: "+edge.weight);
        //}

        Graph graph = transformFromMatrix(generateDemoGraph());
        Node start = graph.nodes.get(1);
        List<Edge> edges = prim(start);
        for (Edge edge : edges) {
            System.out.println("min tree: "+edge.weight);
        }
    }

    
}
