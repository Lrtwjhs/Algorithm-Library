# 26. Remove Duplicates from Sorted Array

- 中文标题：删除有序数组中的重复项
- 难度：简单
- 来源：[LeetCode 26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) · [中文站](https://leetcode.cn/problems/remove-duplicates-from-sorted-array/)

> 题面版权归 LeetCode 所有，此处仅作学习索引；以原站最新表述为准。

## 题目描述

给定一个按 **非递减顺序 **排列的整数数组 `nums`。设 `k` 为 `nums` 中不同元素的数量。

你的任务是：

- **原地** 修改 `nums`，使其前 `k` 个元素按照排序顺序包含每个不同的值，且每个值恰好出现一次。

- 返回 `k`。

只会检查 `nums` 的前 `k` 个元素。剩余元素可以是任意值，并且你不需要改变数组的长度。

**自定义判题：**

判题程序将使用以下代码测试你的解答：

```
int[] nums = [...]; // 输入数组
int[] expectedNums = [...]; // 长度正确的预期答案

int k = removeDuplicates(nums); // 调用你的实现

assert k == expectedNums.length;
for (int i = 0; i < k; i++) {
    assert nums[i] == expectedNums[i];
}
```

如果所有断言都通过，那么你的解答将被 **接受**。

**示例 1：**

```
输入：nums = [1,1,2]
输出：2, nums = [1,2,_]
解释：你的函数应该返回 k = 2，并且 nums 的前两个元素分别为 1 和 2。
返回的 k 之后的元素是什么并不重要（因此用下划线表示）。
```

**示例 2：**

```
输入：nums = [0,0,1,1,1,2,2,3,3,4]
输出：5, nums = [0,1,2,3,4,_,_,_,_,_]
解释：你的函数应该返回 k = 5，并且 nums 的前五个元素分别为 0、1、2、3 和 4。
返回的 k 之后的元素是什么并不重要（因此用下划线表示）。
```

**提示：**

- `1 <= nums.length <= 3 * 10^4`

- `-100 <= nums[i] <= 100`

- `nums` 已按 **非递减 **顺序排列。

## 题目描述（英文原文）

You are given an integer array `nums` sorted in **non-decreasing order**. Let `k` be the number of distinct elements in `nums`.

Your task is to:

- Modify `nums` **in-place** so that its first `k` elements contain each distinct value exactly once, in sorted order.

- Return `k`.

Only the first `k` elements of `nums` are checked. The remaining elements can have any value, and you do not need to change the length of the array.

**Custom Judge:**

The judge will test your solution with the following code:

```
int[] nums = [...]; // Input array
int[] expectedNums = [...]; // The expected answer with correct length

int k = removeDuplicates(nums); // Calls your implementation

assert k == expectedNums.length;
for (int i = 0; i < k; i++) {
    assert nums[i] == expectedNums[i];
}
```

If all assertions pass, then your solution will be **accepted**.

**Example 1:**

```
Input: nums = [1,1,2]
Output: 2, nums = [1,2,_]
Explanation: Your function should return k = 2, with the first two elements of nums being 1 and 2 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).
```

**Example 2:**

```
Input: nums = [0,0,1,1,1,2,2,3,3,4]
Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
Explanation: Your function should return k = 5, with the first five elements of nums being 0, 1, 2, 3, and 4 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).
```

**Constraints:**

- `1 <= nums.length <= 3 * 10^4`

- `-100 <= nums[i] <= 100`

- `nums` is sorted in **non-decreasing** order.
