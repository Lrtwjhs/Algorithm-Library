# 剑指 Offer 34. 二叉树中和为目标值的路径

- 中文标题：二叉树中和为目标值的路径
- 难度：中等
- 来源：[LeetCode 剑指 Offer 34. 二叉树中和为目标值的路径](https://leetcode.com/problems/er-cha-shu-zhong-he-wei-mou-yi-zhi-de-lu-jing-lcof/) · [中文站](https://leetcode.cn/problems/er-cha-shu-zhong-he-wei-mou-yi-zhi-de-lu-jing-lcof/)

> 题面版权归 LeetCode 所有，此处仅作学习索引；以原站最新表述为准。

## 题目描述

给你二叉树的根节点 `root` 和一个整数目标和 `targetSum` ，找出所有 **从根节点到叶子节点** 路径总和等于给定目标和的路径。

**叶子节点** 是指没有子节点的节点。

**示例 1：**

![](https://assets.leetcode.com/uploads/2021/01/18/pathsumii1.jpg)

```
输入：root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
输出：[[5,4,11,2],[5,8,4,5]]
```

**示例 2：**

![](https://assets.leetcode.com/uploads/2021/01/18/pathsum2.jpg)

```
输入：root = [1,2,3], targetSum = 5
输出：[]
```

**示例 3：**

```
输入：root = [1,2], targetSum = 0
输出：[]
```

**提示：**

* 树中节点总数在范围 `[0, 5000]` 内
* `-1000 <= Node.val <= 1000`
* `-1000 <= targetSum <= 1000`

注意：本题与主站 113 题相同：<https://leetcode.cn/problems/path-sum-ii/>

## 题目描述（英文原文）

English description is not available for the problem. Please switch to Chinese.
