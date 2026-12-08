# 剑指 Offer 48. 招式拆解 I

- 中文标题：招式拆解 I
- 难度：中等
- 来源：[LeetCode 剑指 Offer 48. 招式拆解 I](https://leetcode.com/problems/zui-chang-bu-han-zhong-fu-zi-fu-de-zi-zi-fu-chuan-lcof/) · [中文站](https://leetcode.cn/problems/zui-chang-bu-han-zhong-fu-zi-fu-de-zi-zi-fu-chuan-lcof/)

> 题面版权归 LeetCode 所有，此处仅作学习索引；以原站最新表述为准。

## 题目描述

某套连招动作记作序列 `arr`，其中 `arr[i]` 为第 `i` 个招式的名字。请返回 `arr` 中最多可以出连续不重复的多少个招式。

**示例 1：**

```
输入：arr = "dbascDdad"
输出：6
解释：因为连续且最长的招式序列是 "dbascD" 或 "bascDd"，所以其长度为 6。
```

**示例 2：**

```
输入：arr = "KKK"
输出：1
解释：因为无重复字符的最长子串是 "K"，所以其长度为 1。
```

**示例 3：**

```
输入：arr = "pwwkew"
输出：3
解释：因为连续且最长的招式序列是 "wke"，所以其长度为 3。
请注意区分 子串 与 子序列 的概念：你的答案必须是 连续招式 的长度，也就是 子串。而 "pwke" 是一个非连续的 子序列，不是 子串。
```

**提示：**

* `0 <= arr.length <= 40000`
* `arr` 由英文字母、数字、符号和空格组成。

注意：本题与主站 3 题相同：<https://leetcode.cn/problems/longest-substring-without-repeating-characters/>

## 题目描述（英文原文）

English description is not available for the problem. Please switch to Chinese.
