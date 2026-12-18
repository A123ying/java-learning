# java-learning

![Java](https://img.shields.io/badge/Java-21%20LTS-orange)
![JDK](https://img.shields.io/badge/JDK-Amazon%20Corretto%2021-blue)
![Status](https://img.shields.io/badge/status-learning%20in%20public-green)

大一计算机科学在读，按「Java 后端保底 + AI 平台/基础设施冲刺」的长期路线系统学习 Java。
这里存放每周的动手练习代码：全部亲手敲、亲手跑通，并通过口头讲解复验后才入库。

A first-year CS student's Java learning repository. Every file was written by hand,
run successfully, and explained out loud before being committed.

## 环境 / Environment

- JDK: Amazon Corretto 21 (LTS)
- IDE: IntelliJ IDEA / VS Code (Qoder CN)

## 如何运行 / How to run

每个 `.java` 文件都是可独立运行的小练习（带 `main` 方法），在对应目录下：

```bash
javac FileName.java
java FileName
```

## 进度 / Progress

| 周 | 主题 | 状态 |
| --- | --- | --- |
| Week 1 | 环境与 Java 入门：变量、运算符、流程控制 | ✅ 已过关 |
| Week 2 | 面向对象基础：类与对象、封装、构造方法、this | ✅ 已过关 |
| Week 3 | 面向对象进阶：继承、多态、抽象类与接口 | ✅ 已过关 |
| Week 4 | 数组与字符串：遍历、擂台法、顺序查找、String 常用方法 | ✅ 已过关 |
| Week 5 | 集合框架（一）：ArrayList / LinkedList、迭代器、增删改查 | ✅ 已过关 |
| Week 6 | 集合框架（二）：Map、Set 与泛型 | ✅ 已过关封周，代码见 [week06-map-set-generics](week06-map-set-generics/) |
| Week 7 | 异常处理（try/catch/finally、throw/throws、受检/运行时区分） | ✅ 异常整节封账（2026-12-14），代码见 [week07-exceptions](week07-exceptions/)；IO/多线程待巩固验收后开 |

> 注：第 1–5 周已过关，但代码文件尚待从本地 IDE 项目归档补入，对应目录暂时为空。

## 巩固穿插 / Consolidation

前六周自评「刚摸着边、没有熟练掌握」，于是开了一轮门槛并行巩固（2026-12-13 起），
每天一个主题冷启动默写 + 口头复述，验收通过才开 IO/多线程：

| 天 | 主题 | 状态 |
| --- | --- | --- |
| D1 | 多态重点（重写查找、封装校验、Shape 实战） | ✅ 2026-12-13 过关，见 [consolidation/d1-2026-12-13](consolidation/d1-2026-12-13/) |
| D2 | 数组查找/擂台法、String 空白字符 | ✅ 2026-12-13 过关 |
| D3 | List / LinkedList 增删改查与遍历 | ✅ 2026-12-17 过关，见 [consolidation/d3-2026-12-17](consolidation/d3-2026-12-17/) |
| D4 | Map 词频统计、HashSet 去重 | ✅ 2026-12-17 过关，见 [consolidation/d4-2026-12-17](consolidation/d4-2026-12-17/) |
| D5 | 泛型 Box\<T\>、原始类型危险 | ✅ 2026-12-17 过关，见 [consolidation/d5-2026-12-17](consolidation/d5-2026-12-17/) |
| D6 | 综合串联：学生管理小项目 | 🔄 进行中 |
| D7 | 冷启动验收（10 个核心模式限时默写） | ⏳ 2026-12-19 |

## 目录 / Layout

- [week06-map-set-generics/](week06-map-set-generics/) 第 6 周练习：HashMap 词频、HashSet 去重、泛型
- [week07-exceptions/](week07-exceptions/) 第 7 周异常处理练习
- [consolidation/](consolidation/) 前六周巩固穿插练习（每天一个文件夹，含代码与复盘笔记 NOTES.md）
- `week01-basics/` ~ `week05-list/` 第 1–5 周练习（代码待补入）

## 路线 / Roadmap

大一：Java 核心 → 集合/泛型/异常/IO → 数据结构与算法 → MySQL/JDBC → HTTP/REST → Spring Boot，完成一个 Java + MySQL 图书管理后端项目。
之后：大二 Java 进阶（JVM/并发/Redis/Docker）与考研 408 基础，大三进入 AI 工程（RAG/Agent），研究生阶段冲刺分布式、云原生与模型服务/推理优化。
