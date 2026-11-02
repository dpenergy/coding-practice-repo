package binarytree;

import binarytree.pojo.TreeNode;
import binarytree.util.BinaryTreeUtils;

// 用来练习二叉树的相关代码
public class Main01 {
    public static void main(String[] args) {
        TreeNode root = BinaryTreeUtils.binaryTreeGenerator(500, 1, 10000);
        //BinaryTreeUtils.printBinaryTree(root);
        myBinaryPrinter(root);
    }

    /**
     * 重写一遍直观打印二叉树的代码│┌──└──
     */
    public static void myBinaryPrinter(TreeNode root){
        // 1. 首先找到最右的节点，这样才能确定空间，开始打印
        if (root == null) return;

        printSubTree(root.right,true,"");

        System.out.println(root.value);

        printSubTree(root.left,false,"");
    }


    public static void printSubTree(TreeNode root, boolean isRightChild, String prefix){
        if(root.right != null){
            // isRightChild代表root节点的左右性质，但是我们现在是对它的字节的进行左右性质和前缀判断
            String newPrefix = prefix;
            newPrefix += (isRightChild) ? "    " : "│   ";
            printSubTree(root.right,true,newPrefix);
        }

        String branch = (isRightChild) ? "┌── " : "└── ";
        System.out.println(prefix + branch +root.value);

        if(root.left != null){
            String newPrefix = prefix;
            newPrefix += (isRightChild) ? "│   " : "    ";
            printSubTree(root.left,false,newPrefix);
        }
    }
}
