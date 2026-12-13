package binarytree;

import binarytree.pojo.TreeNode;
import binarytree.util.BinaryTreeUtils;

import java.util.ArrayList;
import java.util.List;

public class Main02 {
    public static void main(String[] args) {
        //TreeNode root = BinaryTreeUtils.generateSBT(127);
        TreeNode root = BinaryTreeUtils.generateUpLevelTree(127);
        BinaryTreeUtils.printBinaryTree(root);
        //System.out.println(BinaryTreeUtils.isSBT(root));
        //root.value = 1;
        //System.out.println(BinaryTreeUtils.isSBT(root));
        //System.out.println(BinaryTreeUtils.isCBT(root));
        //System.out.println(BinaryTreeUtils.isBlanceTree(root));
        //System.out.println(BinaryTreeUtils.isSBT2(root));
        //System.out.println(BinaryTreeUtils.isFBT(root));
        List<TreeNode> inOrderNodeList = new ArrayList<>();
        //BinaryTreeUtils.getInOrderTraversalNodeList(root,inOrderNodeList);
        BinaryTreeUtils.getLevelTraversalNodeList(root, inOrderNodeList);
        TreeNode lowerestCommonNode = BinaryTreeUtils.lCA2(root, inOrderNodeList.get(40), inOrderNodeList.get(83));
        if (lowerestCommonNode != null) {
            System.out.println(lowerestCommonNode.value);
        } else {
            System.out.println("null");
        }
    }
}
