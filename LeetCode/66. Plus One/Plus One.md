# 66. Plus One

- 中文标题：加一
- 难度：简单
- 来源：[LeetCode 66. Plus One](https://leetcode.com/problems/plus-one/) · [中文站](https://leetcode.cn/problems/plus-one/)

> 题面版权归 LeetCode 所有，此处仅作学习索引；以原站最新表述为准。

## 题目描述

给定一个由整数数组 `digits` 表示的 **大整数**，其中每个 `digits[i]` 表示该整数的第 `i^th` 位数字。数组中的数字按照从左到右、从最高位到最低位的顺序排列。这个大整数不包含任何前导 `0`。

将这个大整数加一，并返回结果对应的数字数组。

**示例 1：**

**输入：** digits = [1,2,3]

**输出：** [1,2,4]

**解释：**

该数组表示整数 123。将其加一得到 123 + 1 = 124。由于最后一位数字小于 9，因此只需要修改最后一位。

**示例 2：**

**输入：** digits = [4,3,2,1]

**输出：** [4,3,2,2]

**解释：**

该数组表示整数 4321。将其加一得到 4321 + 1 = 4322。高位数字保持不变。

**示例 3：**

**输入：** digits = [9,9,9,9]

**输出：** [1,0,0,0,0]

**解释：**

该数组表示整数 9999。将其加一得到 9999 + 1 = 10000。每个 9 都变为 0，并向左进一位。最后的进位会在最高位新增一个 1，因此结果比原数组多一位。

**示例 4：**

**输入：** digits = [9]

**输出：** [1,0]

**解释：**

该数组表示整数 9。将其加一得到 9 + 1 = 10。这是结果位数比输入位数更多的最小情况。

**提示：**

- `1 <= digits.length <= 100`

- `0 <= digits[i] <= 9`

- `digits` 不包含任何前导 `0`。

## 题目描述（英文原文）

You are given a **large integer** represented as an integer array `digits`, where each `digits[i]` is the `i^th` digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading `0`'s.

Increment the large integer by one and return *the resulting array of digits*.

**Example 1:**

**Input:** digits = [1,2,3]

**Output:** [1,2,4]

**Explanation:**

The array represents the integer 123. Incrementing by one gives 123 + 1 = 124. The last digit is less than 9, so only it changes.

**Example 2:**

**Input:** digits = [4,3,2,1]

**Output:** [4,3,2,2]

**Explanation:**

The array represents the integer 4321. Incrementing by one gives 4321 + 1 = 4322. The leading digits are untouched.

**Example 3:**

**Input:** digits = [9,9,9,9]

**Output:** [1,0,0,0,0]

**Explanation:**

The array represents the integer 9999. Incrementing by one gives 9999 + 1 = 10000. Every 9 becomes 0 and carries one to the left, and the final carry adds a new leading 1, so the result is one digit longer.

**Example 4:**

**Input:** digits = [9]

**Output:** [1,0]

**Explanation:**

**​​​​​​​**The array represents the integer 9. Incrementing by one gives 9 + 1 = 10. This is the smallest case where the result is longer than the input.

**Constraints:**

- `1 <= digits.length <= 100`

- `0 <= digits[i] <= 9`

- `digits` does not contain any leading `0`'s.
