<p align="center">
  <img src="docs/screenshots/banner.png?v=34389f39" alt="Algorithm Library" width="100%">
</p>

<h1 align="center">Algorithm Library</h1>

<p align="center">
  分平台题库 · 一题一目录 · C / Java / Python 三语言
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-8%2B-B07219?logo=openjdk&logoColor=white" alt="Java 8+">
  <img src="https://img.shields.io/badge/LeetCode-%E9%A2%98%E8%A7%A3-FFA116?logo=leetcode&logoColor=white" alt="LeetCode 题解">
  <img src="https://img.shields.io/badge/%E5%8D%8E%E4%B8%BA%E6%9C%BA%E8%AF%95-%E9%A2%98%E8%A7%A3-B03A2E" alt="华为机试题解">
  <img src="https://img.shields.io/badge/%E8%AF%AD%E8%A8%80-C%20%2F%20Java%20%2F%20Python-3F6C5B" alt="C / Java / Python">
</p>

## 一、这是什么

按来源分成两个题库：`LeetCode/` 与 `Huawei/`。每个题目一个独立目录，目录内固定三件东西：

- 题面文件以题目标题命名（如 `Two Sum.md`），写的是题目内容、难度与来源链接
- `C/`、`Java/`、`Python/`：三种语言的实现，同一道题放在各自的目录里

Java 已有完整实现，C 与 Python 目录按同一结构预留，随时可以补入。没有构建系统、没有外部依赖，单文件即可阅读与编译。

## 二、目录结构

```
Algorithm-Library/
├── LeetCode/
│   └── 1. Two Sum/
│       ├── Two Sum.md
│       ├── C/
│       ├── Java/
│       └── Python/
└── Huawei/
    └── HJ1 字符串最后一个单词的长度/
        ├── HJ1 字符串最后一个单词的长度.md
        ├── C/
        ├── Java/
        └── Python/
```

## 三、题解索引

### LeetCode 题解

| 题号 | 题目 | 难度 | C | Java | Python |
|---|---|---|---|---|---|
| 1 | [Two Sum](LeetCode/1.%20Two%20Sum/Two%20Sum.md) | 简单 | — | [Java](LeetCode/1.%20Two%20Sum/Java/) | — |
| 7 | [Reverse Integer](LeetCode/7.%20Reverse%20Integer/Reverse%20Integer.md) | 中等 | — | [Java](LeetCode/7.%20Reverse%20Integer/Java/) | — |
| 9 | [Palindrome Number](LeetCode/9.%20Palindrome%20Number/Palindrome%20Number.md) | 简单 | — | [Java](LeetCode/9.%20Palindrome%20Number/Java/) | — |
| 13 | [Roman to Integer](LeetCode/13.%20Roman%20to%20Integer/Roman%20to%20Integer.md) | 简单 | — | [Java](LeetCode/13.%20Roman%20to%20Integer/Java/) | — |
| 14 | [Longest Common Prefix](LeetCode/14.%20Longest%20Common%20Prefix/Longest%20Common%20Prefix.md) | 简单 | — | [Java](LeetCode/14.%20Longest%20Common%20Prefix/Java/) | — |
| 20 | [Valid Parentheses](LeetCode/20.%20Valid%20Parentheses/Valid%20Parentheses.md) | 简单 | — | [Java](LeetCode/20.%20Valid%20Parentheses/Java/) | — |
| 21 | [Merge Two Sorted Lists](LeetCode/21.%20Merge%20Two%20Sorted%20Lists/Merge%20Two%20Sorted%20Lists.md) | 简单 | — | [Java](LeetCode/21.%20Merge%20Two%20Sorted%20Lists/Java/) | — |
| 26 | [Remove Duplicates from Sorted Array](LeetCode/26.%20Remove%20Duplicates%20from%20Sorted%20Array/Remove%20Duplicates%20from%20Sorted%20Array.md) | 简单 | — | [Java](LeetCode/26.%20Remove%20Duplicates%20from%20Sorted%20Array/Java/) | — |
| 27 | [Remove Element](LeetCode/27.%20Remove%20Element/Remove%20Element.md) | 简单 | — | [Java](LeetCode/27.%20Remove%20Element/Java/) | — |
| 28 | [Find the Index of the First Occurrence in a String](LeetCode/28.%20Find%20the%20Index%20of%20the%20First%20Occurrence%20in%20a%20String/Find%20the%20Index%20of%20the%20First%20Occurrence%20in%20a%20String.md) | 简单 | — | [Java](LeetCode/28.%20Find%20the%20Index%20of%20the%20First%20Occurrence%20in%20a%20String/Java/) | — |
| 35 | [Search Insert Position](LeetCode/35.%20Search%20Insert%20Position/Search%20Insert%20Position.md) | 简单 | — | [Java](LeetCode/35.%20Search%20Insert%20Position/Java/) | — |
| 38 | [Count and Say](LeetCode/38.%20Count%20and%20Say/Count%20and%20Say.md) | 中等 | — | [Java](LeetCode/38.%20Count%20and%20Say/Java/) | — |
| 53 | [Maximum Subarray](LeetCode/53.%20Maximum%20Subarray/Maximum%20Subarray.md) | 中等 | — | [Java](LeetCode/53.%20Maximum%20Subarray/Java/) | — |
| 58 | [Length of Last Word](LeetCode/58.%20Length%20of%20Last%20Word/Length%20of%20Last%20Word.md) | 简单 | — | [Java](LeetCode/58.%20Length%20of%20Last%20Word/Java/) | — |
| 66 | [Plus One](LeetCode/66.%20Plus%20One/Plus%20One.md) | 简单 | — | [Java](LeetCode/66.%20Plus%20One/Java/) | — |
| 67 | [Add Binary](LeetCode/67.%20Add%20Binary/Add%20Binary.md) | 中等 | — | [Java](LeetCode/67.%20Add%20Binary/Java/) | — |

第 28 题原名为 `Implement strStr()`，LeetCode 改题名后沿用旧解法，Java 方法名仍为 `strStr`。

### 华为机试

| 题目 | C | Java | Python |
|---|---|---|---|
| [HJ1 字符串最后一个单词的长度](Huawei/HJ1%20字符串最后一个单词的长度/HJ1%20字符串最后一个单词的长度.md) | — | [Java](Huawei/HJ1%20字符串最后一个单词的长度/Java/) | — |
| [HJ2 计算某字符出现次数](Huawei/HJ2%20计算某字符出现次数/HJ2%20计算某字符出现次数.md) | — | [Java](Huawei/HJ2%20计算某字符出现次数/Java/) | — |
| [HJ3 明明的随机数](Huawei/HJ3%20明明的随机数/HJ3%20明明的随机数.md) | — | [Java](Huawei/HJ3%20明明的随机数/Java/) | — |

## 四、代码约定

- **LeetCode**：`class Solution`，只保留方法实现，不做输入输出
- **华为机试**：`public class Main` + `main` 方法，面向 stdin / stdout
- 同一题的不同语言实现互不影响，放在各自的 `C/`、`Java/`、`Python/` 目录
- 每个 `.java` 文件顶部注明创建者、日期与题目链接
- 不引入工具类与框架，保持单文件可读

## 五、如何运行

### 华为机试

Java 实现位于 `Java/` 子目录，文件里有 `main`：

```bash
cd "Huawei/HJ1 字符串最后一个单词的长度/Java"
javac "方法一：Scanner 逐个读词（推荐，最简洁）.java"
java Main
```

路径和文件名含空格与中文，命令里需要加引号。

### LeetCode

`Java/` 目录下是 `Solution` 类，没有 `main`：

1. 用 IntelliJ IDEA 打开单个文件
2. 在测试类或临时 `main` 中构造输入并调用对应方法
3. 或直接粘贴到 LeetCode 提交框运行

JDK 8 及以上即可（其中一版 HJ2 解法用到了 Stream）。

## 六、说明

- LeetCode 题面从 leetcode.com 抓取英文原文，版权归 LeetCode 所有，仅作学习索引，以原站最新表述为准
- 华为题面来自公开机试题整理，中文表述
- 题目会持续补充，解法优先保证「能讲清楚」，其次才是代码长度
- 仓库没有引入测试框架，验证以「本地编译 + 手动用例」为主

---

<p align="center">
  <sub>把每一道题，写成能讲给别人听的解法 —— © Lrtwjhs</sub>
</p>
