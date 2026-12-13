package binarytree.util;

import binarytree.pojo.TreeNode;
import binarytree.pojo.WithParentNode;

import java.util.*;

public class BinaryTreeUtils {

    // ------------------- 生成二叉树 -------------------
    /**
     * 生成完成二叉树
     */
    public static TreeNode generateBinaryTree(int nodeCounts, int min, int max) {
        // 1. 将所有节点创建出来，并放到数组里面
        TreeNode[] nodes = new TreeNode[nodeCounts];
        for (int i = 0; i < nodes.length; i++) {
            nodes[i] = new TreeNode((int) (Math.random() * (max - min + 1) + min));
        }

        // 2. 按照数组的索引关系将二叉树的节点连接起来形成二叉树
        for (int i = 0; i < nodes.length; i++) {
            nodes[i].left = 2 * i + 1 <= nodes.length - 1 ? nodes[2 * i + 1] : null;
            nodes[i].right = 2 * i + 2 <= nodes.length - 1 ? nodes[2 * i + 2] : null;
        }

        return nodes[0];
    }

    /**
     * 生成一颗按照层序遍历值依次增加的完全二叉树
     */
    public static TreeNode generateUpLevelTree(int nodeCounts) {
        TreeNode[] nodes = new TreeNode[nodeCounts];
        for (int i = 0; i < nodeCounts; i++) {
            nodes[i] = new TreeNode(0);
        }
        for (int i = 0; i < nodeCounts; i++) {
            if(2*i+1 < nodeCounts){ // 左子节点
                nodes[i].left = nodes[2*i+1];
            }
            if(2*i+2 < nodeCounts){ // 有子节点
                nodes[i].right = nodes[2*i+2];
            }
        }
        List<TreeNode> levelNodeList = new ArrayList<>();
        getLevelTraversalNodeList(nodes[0],levelNodeList);
        for (int i = 0; i < levelNodeList.size(); i++) {
            levelNodeList.get(i).value = i+1;
        }

        return nodes[0];
    }

    /**
     * 生成一颗最简单的搜索二叉树
     * @param nodeCounts 节点数量
     */
    public static TreeNode generateSBT(int nodeCounts) {
        TreeNode[] nodes = new TreeNode[nodeCounts];
        for (int i = 0; i < nodeCounts; i++) {
            nodes[i] = new TreeNode(0);
        }
        for (int i = 0; i < nodeCounts; i++) {
            if(2*i+1 < nodeCounts){ // 左子节点
                nodes[i].left = nodes[2*i+1];
            }
            if(2*i+2 < nodeCounts){ // 有子节点
                nodes[i].right = nodes[2*i+2];
            }
        }

        List<TreeNode> inOrderNodeList = new ArrayList<>();
        getInOrderTraversalNodeList(nodes[0], inOrderNodeList);
        for (int i = 0; i < inOrderNodeList.size(); i++) {
            inOrderNodeList.get(i).value = i+1;
        }

        return nodes[0];
    }

    public static WithParentNode generateWithParrentTree(int nodeCounts) {
        WithParentNode[] nodes = new WithParentNode[nodeCounts];
        for (int i = 0; i < nodeCounts; i++) {
            nodes[i] = new WithParentNode(0); // 每个节点的实际类型都是WithParentNode
        }
        for (int i = 0; i < nodeCounts; i++) {
            if(2*i+1 < nodeCounts) {
                nodes[i].left = nodes[2*i+1];
            }
            if(2*i+2 < nodeCounts) {
                nodes[i].right = nodes[2*i+2];
            }
            if(i!=0 && (i-1)/2 >= 0) {
                nodes[i].parent = nodes[(i-1)/2];
            }
        }

        List<TreeNode> inOrderNodeList = new ArrayList<>();
        //List<WithParrentNode> withParrentNodeList = new ArrayList<>(); 泛型容器本身严格匹配，泛型不具备继承性，但是里面的数据可以是继承的
        getInOrderTraversalNodeList(nodes[0],inOrderNodeList);
        for (int i = 0; i < inOrderNodeList.size(); i++) {
            inOrderNodeList.get(i).value = i+1;
        }

        return nodes[0];
    }

    // ------------------- 打印二叉树 -------------------
    /**
     * 直观打印树的结构（包括各种二叉树）
     */
    public static void printBinaryTree(TreeNode root) {
        if (root == null) {
            System.out.println("(empty)");
            return;
        }

        // 右子树打印在上方
        printSubTree(root.right, "", false);

        // 打印根节点
        System.out.println(root.value);

        // 左子树打印在下方
        printSubTree(root.left, "", true);
    }
    private static void printSubTree(TreeNode node, String prefix, boolean isLeftChild) {
        if (node == null) {
            return;
        }

        /*
         * 先打印右子树，使右子树出现在当前节点上方
         */
        if (node.right != null) {
            String nextPrefix = prefix + (isLeftChild ? "│   " : "    ");
            printSubTree(node.right, nextPrefix, false);
        }

        /*
         * 当前节点：
         * 右孩子使用 ┌──
         * 左孩子使用 └──
         */
        String branch = isLeftChild ? "└── " : "┌── ";
        System.out.println(prefix + branch + node.value);

        /*
         * 再打印左子树，使左子树出现在当前节点下方
         */
        if (node.left != null) {
            String nextPrefix = prefix + (isLeftChild ? "    " : "│   ");
            printSubTree(node.left, nextPrefix, true);
        }
    }


    public static void myPrintBinaryTree(TreeNode root) {
        if (root == null) return;

        // 首先打印右子树
        myPrintSubTree(root.right, "", true);
        // 再打印根节点
        System.out.println(root.value);

        // 最后打印左子树
        myPrintSubTree(root.left, "", false);
    }
    private static void myPrintSubTree(TreeNode cur, String prefix, boolean isRightChild) {
        if (cur == null) return;

        // 首先递归到最右
        if (cur.right != null) {
            String nextPrefix = prefix + (isRightChild ? "    " : "│   ");
            myPrintSubTree(cur.right, nextPrefix, true);
        }

        // 打印cur节点
        String branch = isRightChild ? "┌── " : "└── ";
        System.out.println(prefix + branch + cur.value);

        // 在递归打印左子树
        if (cur.left != null) {
            String nextPrefix = prefix + (isRightChild ? "│   " : "    ");
            myPrintSubTree(cur.left, nextPrefix, false);
        }
    }



    // ------------------- 获取二叉树信息 -------------------
    /**
     * 获取中序遍历二叉树的节点列表
     * @param inOrderNodeList 存放节点的列表
     */
    public static void getInOrderTraversalNodeList(TreeNode root, List<TreeNode> inOrderNodeList) {
        if(root == null) return;
        getInOrderTraversalNodeList(root.left, inOrderNodeList);
        inOrderNodeList.add(root);
        getInOrderTraversalNodeList(root.right, inOrderNodeList);
    }

    /**
     * 获取层序遍历二叉树的节点列表
     * @param levelNodeList 存放节点的列表
     */
    public static void getLevelTraversalNodeList(TreeNode root, List<TreeNode> levelNodeList) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()) {
            TreeNode node = queue.poll();
            levelNodeList.add(node);
            if(node.left != null) {
                queue.add(node.left);
            }
            if(node.right != null) {
                queue.add(node.right);
            }
        }
    }




    // ------------------- 判断二叉树 -------------------

    public static Integer preValue = Integer.MIN_VALUE;
    /**
     * 判断是否为搜索二叉树
     */
    public static boolean isSBT(TreeNode root) {
        if (root == null) return true;

        boolean leftIsSBT = isSBT(root.left);
        if (!leftIsSBT) return false;

        if(root.value < preValue) return false;
        else preValue = root.value;

        return isSBT(root.right);
    }

    /**
     * 使用二叉树套路判断是否为搜索二叉树
     */
    public static boolean isSBT2(TreeNode root) {
        return processCheckSBT(root).isSBT;
    }
    public static SBTInfo processCheckSBT(TreeNode root) {
        if(root == null) return null; // 空的时候没法返回SBTInfo所以返回null

        // 黑盒拿到左右子树的信息
        SBTInfo leftInfo =  processCheckSBT(root.left);
        SBTInfo rightInfo = processCheckSBT(root.right);

        // 提前返回
        if(
                (leftInfo != null && !leftInfo.isSBT) ||
                (rightInfo != null && !rightInfo.isSBT)
        ) return new SBTInfo(null,null,false);
        if(
                (leftInfo!=null && rightInfo!=null) &&
                (leftInfo.max >= root.value || rightInfo.min <= root.value )
        ) return new SBTInfo(null,null,false);

        int min = root.value;
        int max = root.value;
        if(leftInfo != null) min = leftInfo.min;
        if(rightInfo != null) max = rightInfo.max;

        return new SBTInfo(min,max,true);
    }
    public static class SBTInfo {
        private Integer max;
        private Integer min;
        private boolean isSBT;

        public SBTInfo(Integer max, Integer min, boolean isSBT) {
            this.max = max;
            this.min = min;
            this.isSBT = isSBT;
        }
    }

    /**
     * 判断是否为完全二叉树
     */
    public static boolean isCBT(TreeNode root) {
        boolean leaf = false;
        TreeNode l = null;
        TreeNode r = null;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            l = node.left;
            r = node.right;
            if((l == null && r != null) || (leaf && (l != null || r != null))) {
                return false;
            }

            if(l != null && r == null) leaf = true;

            if(l != null) queue.add(l);
            if(r != null) queue.add(r);
        }

        return true;
    }

    /**
     * 判断一颗树是否为平衡二叉树
     */
    public static boolean isBlanceTree(TreeNode root) {
        return checkBalance(root).isBalance;
    }
    public static ReturnType checkBalance(TreeNode root) {
        if (root == null) return new ReturnType(true, 0);

        ReturnType leftReturnType = checkBalance(root.left); // 这里先是一个黑盒
        ReturnType rightReturnType = checkBalance(root.right);

        int height = Math.max(leftReturnType.height, rightReturnType.height) + 1;
        boolean isBalance = leftReturnType.isBalance && rightReturnType.isBalance && Math.abs(leftReturnType.height - rightReturnType.height) <= 1;

        return new ReturnType(isBalance, height);
    }
    public static class ReturnType {
        private boolean isBalance;
        private Integer height;
        public ReturnType(boolean isBalance, Integer height) {
            this.isBalance = isBalance;
            this.height = height;
        }
    }


    /**
     * 判断是否为满二叉树
     */
    public static boolean isFBT(TreeNode root) {
        if (root == null) return true;
        FBTInfo info = processCheckFBT(root);
        // 位运算的优先级小于算术运算
        return info.nodes == (1 << info.height) -1;
    }
    public static FBTInfo processCheckFBT(TreeNode root) {
        if (root == null) return new FBTInfo(0,0);

        FBTInfo leftInfo = processCheckFBT(root.left);
        FBTInfo rightInfo = processCheckFBT(root.right);

        return new FBTInfo(
                leftInfo.nodes+rightInfo.nodes+1,
                Math.max(leftInfo.height,  rightInfo.height)+1
                );
    }
    public static class FBTInfo {
        private Integer nodes;
        private Integer height;
        public FBTInfo(Integer nodes, Integer height) {
            this.nodes = nodes;
            this.height = height;
        }
    }






    // ------------------- 处理二叉树问题 -------------------

    /**
     * 获取最左的节点
     */
    public static TreeNode getFinalLeft(TreeNode root) {
        if(root == null) return null;
        while(root.left != null) root = root.left;
        return root;
    }
    /**
     * 非常规方式找到并返回任意两个节点的最低公共祖先（lowerest common ancestor）
     */
    public static TreeNode lCA(TreeNode root,TreeNode o1,TreeNode o2) {
        if(root == null || root == o1 || root == o2) return root;

        TreeNode left = lCA(root.left, o1, o2);
        TreeNode right = lCA(root.right, o1, o2);

        if(left != null && right != null) return root;
        return left != null ? left : right;
    }

    /**
     * 常规方式找到并返回任意两个节点的最低公共祖先
     */
    public static TreeNode lCA2(TreeNode root,TreeNode o1,TreeNode o2) {
        // 1. 遍历树，记录父子关系
        HashMap<TreeNode, TreeNode> fatherMap = new HashMap<>();
        fatherMap.put(root,root);
        setFatherMap(root, fatherMap);

        HashSet<TreeNode> set1 = new HashSet<>();
        TreeNode cur = o1;
        while(cur != fatherMap.get(cur)) {
            set1.add(cur);
            cur = fatherMap.get(cur);
        }

        cur = o2;
        while(cur != fatherMap.get(cur)) {
            if(set1.contains(cur)) {
                return cur;
            }
            cur = fatherMap.get(cur);
        }

        return root;
    }
    public static void setFatherMap(TreeNode root,HashMap<TreeNode, TreeNode> fatherMap) {
        if(root == null) return;

        setFatherMap(root.left,fatherMap);
        setFatherMap(root.right,fatherMap);

        if(root.left != null) fatherMap.put(root.left,root);
        if(root.right != null) fatherMap.put(root.right,root);
    }

    /**
     * 查找后继节点（带有父指针的二叉树）
     */
    public static WithParentNode findNextNode(WithParentNode root, WithParentNode currentNode) {
        if(currentNode.right != null) return (WithParentNode) getFinalLeft(currentNode.right);

        if(currentNode.parent == null) return null;

        TreeNode parent = currentNode.parent;
        TreeNode curNode = currentNode;
        // 左中右，我们需要为左，然后中就是我们需要寻找的后继节点
        while(parent.right == curNode) { // 比较的是引用地址
            curNode = parent;
            parent = ((WithParentNode)parent).parent; // 为了兼顾left和right的正常使用我们需要使用TreeNode类型为基准需要的时候在进行强转
        }

        return (WithParentNode) parent;
    }

    /**
     * 先序遍历序列化二叉树
     */
    public static String beforeSerialize(TreeNode root) {
        if(root == null) return "#_";
        StringBuilder sb = new StringBuilder();
        sb.append(root.value+"_");
        sb.append(beforeSerialize(root.left));
        sb.append(beforeSerialize(root.right));
        return sb.toString();
    }
    /**
     * 反先序遍历序列化
     */
    public static TreeNode beforeDeserialize(String serializedBinaryTree) {
        String[] strNodes = serializedBinaryTree.split("_");
        Queue<String> strNodeQueue = new LinkedList<>();
        strNodeQueue.addAll(Arrays.asList(strNodes));
        return handleStrNodeQueue(strNodeQueue);
    }
    private static TreeNode handleStrNodeQueue(Queue<String> strNodeQueue) {
        if(strNodeQueue.isEmpty()) return null;
        String strNode = strNodeQueue.poll();
        if(strNode.equals("#")) return null;

        TreeNode root = new TreeNode(Integer.valueOf(strNode));
        root.left = handleStrNodeQueue(strNodeQueue);
        root.right = handleStrNodeQueue(strNodeQueue);
        return root;
    }
}
