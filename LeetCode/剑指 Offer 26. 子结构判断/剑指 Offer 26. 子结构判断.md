# 剑指 Offer 26. 子结构判断

- 中文标题：子结构判断
- 难度：中等
- 来源：[LeetCode 剑指 Offer 26. 子结构判断](https://leetcode.com/problems/shu-de-zi-jie-gou-lcof/) · [中文站](https://leetcode.cn/problems/shu-de-zi-jie-gou-lcof/)

> 题面版权归 LeetCode 所有，此处仅作学习索引；以原站最新表述为准。

## 题目描述

给定两棵二叉树 `tree1` 和 `tree2`，判断 `tree2` 是否以 `tree1` 的某个节点为根的子树具有 **相同的结构和节点值** 。
注意，**空树**不会是以 `tree1` 的某个节点为根的子树具有 **相同的结构和节点值** 。

**示例 1：**

![](https://pic.leetcode.cn/1694684670-vwyIgY-two_tree.png)

```
输入：tree1 = [1,7,5], tree2 = [6,1]
输出：false
解释：tree2 与 tree1 的一个子树没有相同的结构和节点值。
```

**示例 2：**

![](https://pic.leetcode.cn/1694685602-myWXCv-two_tree_2.png)

```
输入：tree1 = [3,6,7,1,8], tree2 = [6,1]
输出：true
解释：tree2 与 tree1 的一个子树拥有相同的结构和节点值。即 6 - > 1。
```

**提示：**

`0 <= 节点个数 <= 10000`

## 题目描述（英文原文）

English description is not available for the problem. Please switch to Chinese.
