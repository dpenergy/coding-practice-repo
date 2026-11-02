class TreeNode:
    """Python里面定义节点"""
    # 实现魔术方法
    def __init__(self,val):
        self.val = val # 自定义类使用__dict__动态存储属性，随时都可以添加
        self.right = None
        self.left = None

    def __repr__(self):
        return f"Student({self.val})"

class BinaryTree:
    def __init__(self):
        self.root = TreeNode(1)
        self.root.left = TreeNode(2)
        self.root.right = TreeNode(3)
        self.root.left.left = TreeNode(4)
        self.root.left.right = TreeNode(5)
        self.root.right.left = TreeNode(6)
        self.root.right.right = TreeNode(7)

    
    # 参数使用=就是默认的值，如果没有传递值就采用默认的值
    def pretty_print(self, node=None, prefix="", is_left=True):
            """可视化打印树结构"""
            if node is None:
                node = self.root
            if node is None:
                print("(空树)")
                return
    
            if node.right:
                self.pretty_print(node.right, prefix + ("│   " if is_left else "    "), False)
    
            print(prefix + ("└── " if is_left else "┌── ") + str(node.val))
    
            if node.left:
                self.pretty_print(node.left, prefix + ("    " if is_left else "│   "), True)

# 创建类的实例必须是类名加括号，括号不可以省略，即便没有参数也不可以省略
a_tree = BinaryTree()

a_tree.pretty_print()