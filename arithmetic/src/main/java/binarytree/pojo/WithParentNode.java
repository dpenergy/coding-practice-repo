package binarytree.pojo;

public class WithParentNode extends TreeNode{
    public TreeNode parent;
    //public WithParentNode left; // 发生字段隐藏而非重写覆盖
    //public WithParentNode right;

    // java中的类不要重写字段，会导致字段隐藏，以前的调用值全部变成null或者其它默认值

    // 这样确保在调用.parrent/left/right时都是调用的TreeNode类型，同时避免字段隐藏
    // 在生成树的过程中，调用子节点时赋值，将子类对象引用WithParentNode赋值给父类引用TreeNode没有问题
    // 在获取父子节点的时候获取的是父类类型TreeNode，需要强制类型转换为WithParentNode

    public WithParentNode(int val) {
        super(val);
    }
}
