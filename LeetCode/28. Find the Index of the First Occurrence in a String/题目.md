# 28. Find the Index of the First Occurrence in a String

- 难度：Easy
- 备注：原题名为 Implement strStr()，Java 方法名仍为 `strStr`。
- 来源：[LeetCode 28. Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)

> 题面版权归 LeetCode 所有，此处仅作学习索引；以原站最新表述为准。

## 题目描述

Given two strings `needle` and `haystack`, return the index of the first occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.

**Example 1:**

```
Input: haystack = "sadbutsad", needle = "sad"
Output: 0
Explanation: "sad" occurs at index 0 and 6.
The first occurrence is at index 0, so we return 0.
```

**Example 2:**

```
Input: haystack = "leetcode", needle = "leeto"
Output: -1
Explanation: "leeto" did not occur in "leetcode", so we return -1.
```

**Constraints:**

- `1 <= haystack.length, needle.length <= 10^4`

- `haystack` and `needle` consist of only lowercase English characters.
