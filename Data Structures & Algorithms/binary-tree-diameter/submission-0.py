# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        if not root: 
            return 0
        self.res = 0
        self._height(root)
        return self.res
    def _height(self, root: TreeNode) -> int:
        if not root: 
            return 0
        left = self._height(root.left)
        right = self._height(root.right)
        self.res = max(self.res, left+right)
        return 1 + max(left, right)
