from collections import deque


class TreeNode:
    """二叉树节点"""
    # 使用前后__代表魔术方法，它们是python内置的协议/接口，名称是固定的，就是需要你自己去实现里面的内容
    def __init__(self, val):
        self.val = val
        self.left = None
        self.right = None

    def __repr__(self):
        return f"TreeNode({self.val})"


class BinaryTree:
    """基础二叉树（二叉搜索树 BST）"""

    def __init__(self, root=None):
        self.root = root

    # ======================== 插入 ========================
    def insert(self, val):
        """插入节点（BST 规则：左小右大）"""
        if self.root is None:
            self.root = TreeNode(val)
        else:
            self._insert(self.root, val)

    def _insert(self, node, val):
        if val < node.val:
            if node.left is None:
                node.left = TreeNode(val)
            else:
                self._insert(node.left, val)
        elif val > node.val:
            if node.right is None:
                node.right = TreeNode(val)
            else:
                self._insert(node.right, val)
        # val == node.val 时不插入（去重）

    # ======================== 查找 ========================
    def search(self, val):
        """查找值为 val 的节点，返回节点或 None"""
        return self._search(self.root, val)

    def _search(self, node, val):
        if node is None:
            return None
        if val == node.val:
            return node
        elif val < node.val:
            return self._search(node.left, val)
        else:
            return self._search(node.right, val)

    # ======================== 删除 ========================
    def delete(self, val):
        """删除值为 val 的节点"""
        self.root = self._delete(self.root, val)

    def _delete(self, node, val):
        if node is None:
            return None

        if val < node.val:
            node.left = self._delete(node.left, val)
        elif val > node.val:
            node.right = self._delete(node.right, val)
        else:
            # 找到目标节点，分三种情况
            # 1. 叶子节点 / 2. 只有一个子节点
            if node.left is None:
                return node.right
            elif node.right is None:
                return node.left
            # 3. 有两个子节点：用右子树最小值替换
            else:
                min_node = self._get_min(node.right)
                node.val = min_node.val
                node.right = self._delete(node.right, min_node.val)
        return node

    def _get_min(self, node):
        """获取某子树中值最小的节点"""
        while node.left:
            node = node.left
        return node

    # ======================== 遍历 ========================
    def preorder(self):
        """前序遍历：根 -> 左 -> 右"""
        result = []
        self._preorder(self.root, result)
        return result

    def _preorder(self, node, result):
        if node:
            result.append(node.val)
            self._preorder(node.left, result)
            self._preorder(node.right, result)

    def inorder(self):
        """中序遍历：左 -> 根 -> 右（BST 中序遍历结果是有序的）"""
        result = []
        self._inorder(self.root, result)
        return result

    def _inorder(self, node, result):
        if node:
            self._inorder(node.left, result)
            result.append(node.val)
            self._inorder(node.right, result)

    def postorder(self):
        """后序遍历：左 -> 右 -> 根"""
        result = []
        self._postorder(self.root, result)
        return result

    def _postorder(self, node, result):
        if node:
            self._postorder(node.left, result)
            self._postorder(node.right, result)
            result.append(node.val)

    def levelorder(self):
        """层序遍历（BFS，逐层从左到右）"""
        if not self.root:
            return []
        result = []
        queue = deque([self.root])
        while queue:
            node = queue.popleft()
            result.append(node.val)
            if node.left:
                queue.append(node.left)
            if node.right:
                queue.append(node.right)
        return result

    # ======================== 工具方法 ========================
    def height(self):
        """计算树的高度"""
        return self._height(self.root)

    def _height(self, node):
        if node is None:
            return 0
        return 1 + max(self._height(node.left), self._height(node.right))

    def count(self):
        """统计节点总数"""
        return self._count(self.root)

    def _count(self, node):
        if node is None:
            return 0
        return 1 + self._count(node.left) + self._count(node.right)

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


# ======================== 测试 ========================
if __name__ == "__main__":
    tree = BinaryTree()

    # 插入节点
    for val in [50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45]:
        tree.insert(val)

    print("=" * 50)
    print("可视化树结构：")
    print("=" * 50)
    tree.pretty_print()

    print("\n" + "=" * 50)
    print("遍历结果：")
    print("=" * 50)
    print(f"前序遍历: {tree.preorder()}")
    print(f"中序遍历: {tree.inorder()}  ← BST中序遍历为有序序列")
    print(f"后序遍历: {tree.postorder()}")
    print(f"层序遍历: {tree.levelorder()}")

    print("\n" + "=" * 50)
    print("树信息：")
    print("=" * 50)
    print(f"树高度: {tree.height()}")
    print(f"节点总数: {tree.count()}")

    print("\n" + "=" * 50)
    print("查找测试：")
    print("=" * 50)
    print(f"查找 40: {tree.search(40)}")
    print(f"查找 99: {tree.search(99)}")

    print("\n" + "=" * 50)
    print("删除节点 30（有两个子节点）：")
    print("=" * 50)
    tree.delete(30)
    tree.pretty_print()
    print(f"\n中序遍历: {tree.inorder()}")