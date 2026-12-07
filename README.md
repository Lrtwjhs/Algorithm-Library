<p align="center">
  <img src="docs/screenshots/banner.png" alt="Algorithm Library" width="100%">
</p>

<h1 align="center">Algorithm Library</h1>

<p align="center">
  Java 算法练习题库 · 面试题解与机试解法
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-8%2B-B07219?logo=openjdk&logoColor=white" alt="Java 8+">
  <img src="https://img.shields.io/badge/LeetCode-16%20%E9%A2%98-FFA116?logo=leetcode&logoColor=white" alt="LeetCode 16">
  <img src="https://img.shields.io/badge/%E5%8D%8E%E4%B8%BA%E6%9C%BA%E8%AF%95-3%20%E9%A2%98-B03A2E" alt="华为机试 3 题">
  <img src="https://img.shields.io/badge/%E6%9E%84%E5%BB%BA-%E6%97%A0%E9%9C%80-3F6C5B" alt="无需构建">
</p>

## 一、这是什么

这是一个纯 Java 的算法练习仓库，按来源分为两部分：

- **LeetCode**：按题号整理的单文件题解，统一 `Solution` 类，适合面试前快速回顾
- **Huawei**：华为机试真题，同一题目保留多种解法，从「机试推荐」到「面试手写」各有取舍

没有构建系统、没有外部依赖，每个 `.java` 文件都可以单独阅读、单独编译。

## 二、题解索引

### LeetCode（16 题）

| 题号 | 题目 |
|---|---|
| 1 | Two Sum |
| 7 | Reverse Integer |
| 9 | Palindrome Number |
| 13 | Roman to Integer |
| 14 | Longest Common Prefix |
| 20 | Valid Parentheses |
| 21 | Merge Two Sorted Lists |
| 26 | Remove Duplicates from Sorted Array |
| 27 | Remove Element |
| 28 | Implement strStr() |
| 35 | Search Insert Position |
| 38 | Count and Say |
| 53 | Maximum Subarray |
| 58 | Length of Last Word |
| 66 | Plus One |
| 67 | Add Binary |

文件命名为 `题号. 英文标题.java`，例如 `53. Maximum Subarray.java`，正文是可直接提交的 `Solution` 类。

### 华为机试（3 题 / 9 份解法）

| 题目 | 解法数 | 说明 |
|---|---|---|
| HJ1 字符串最后一个单词的长度 | 3 | Scanner 逐个读词、整行读取、从后往前扫描 |
| HJ2 计算某字符出现次数 | 3 | 逐字符遍历、统一转小写后计数、Java 8 Stream |
| HJ3 明明的随机数 | 3 | boolean 桶、TreeSet、数组排序去重 |

同一题目的解法按 `方法一 / 方法二 / 方法三` 命名，文件名里直接标注了推荐程度与适用场景。

## 三、代码约定

- **LeetCode**：`public class Solution`，只保留方法实现，不做输入输出
- **华为机试**：`public class Main` + `main` 方法，面向 stdin / stdout
- 每个文件顶部注明创建者、日期与题目链接（LeetCode 部分）
- 不引入工具类与框架，保持单文件可读

## 四、如何运行

### 华为机试

文件里有 `main`，编译后直接跑：

```bash
cd "Huawei/HJ1 字符串最后一个单词的长度"
javac "方法一：Scanner 逐个读词（推荐，最简洁）.java"
java Main
```

路径和文件名含空格与中文，命令里需要加引号。

### LeetCode

文件里只有 `Solution` 类，没有 `main`：

1. 用 IntelliJ IDEA 打开单个文件
2. 在测试类或临时 `main` 中构造输入并调用对应方法
3. 或直接粘贴到 LeetCode 提交框运行

JDK 8 及以上即可（其中一版 HJ2 解法用到了 Stream）。

## 五、目录结构

```
Algorithm-Library/
├── LeetCode/                  LeetCode 单文件题解（16 题）
│   ├── 1. Two Sum.java
│   ├── 53. Maximum Subarray.java
│   └── ...
└── Huawei/                    华为机试（3 题，每题 2~3 种解法）
    ├── HJ1 字符串最后一个单词的长度/
    ├── HJ2 计算某字符出现次数/
    └── HJ3 明明的随机数/
```

## 六、说明

- 题目会持续补充，解法优先保证「能讲清楚」，其次才是代码长度
- 同一题的多份解法不是凑数：分别对应机试、面试手写与工程写法，便于对比取舍
- 仓库没有引入测试框架，验证以「本地编译 + 手动用例」为主

---

<p align="center">
  <sub>把每一道题，写成能讲给别人听的解法 —— © Lrtwjhs</sub>
</p>
