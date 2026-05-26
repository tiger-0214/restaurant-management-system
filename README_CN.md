[English](./README.md) | 中文版

# 🍽️ 餐厅管理系统

[![Java](https://img.shields.io/badge/Java-17-red.svg)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Maven-3.x-C71A36.svg)](https://maven.apache.org/)

一个渐进式 Java 项目，通过 4 个 Assignment 逐步搭建功能完整的餐厅管理系统，从零实现核心数据结构。

---

## 版本演进（4 个阶段）

### v1.0 — 基础管理
| 系统 | 数据结构 | 操作 |
|------|----------|------|
| 排队队列 | **队列（Queue）** | 入队 / 出队 / 查看全部 |
| 餐桌管理 | **列表（List）** | 检查空位 / 分配 / 清理 |
| 餐盘清理 | **栈（Stack）**（累加器） | 添加脏盘 / 清洗 |

### v2.0 — VIP 与优先级
| 系统 | 数据结构 | 新增功能 |
|------|----------|----------|
| 排队队列 | **优先队列（PriorityQueue）** | VIP 优先通道（O(log n)） |
| 餐桌管理 | List | 容量查询、座位数、空桌 ID |
| 服务员列表 | **AVL 树** | 服务员查找、字典模式 |

### v3.0 — 团队入场与菜单
| 系统 | 数据结构 | 新增功能 |
|------|----------|----------|
| 排队队列 | Queue + PriorityQueue | 团队创建、VIP 团队 |
| 菜单管理 | **Trie（前缀树）** | 添加菜品、推荐、下单、热门排行 |
| 依赖图 | **有向图** | 菜品关系、环路检测 |

### v4.0 — 高级菜单与套餐
| 系统 | 数据结构 | 新增功能 |
|------|----------|----------|
| 菜单管理 | Trie + HashTable | 分类管理、子集查询 |
| 套餐构建 | **图 + DFS** | 菜品序列、套餐生成、环路检测 |
| 分类系统 | **HashTable + Set** | 分类增删改查、菜品分类隶属 |

---

## 项目结构

```
restaurant-management-system/
├── src/main/java/ds1/
│   ├── 1.0-*.java          # Assignment 1：队列、栈、基础餐厅
│   ├── 1.5-*.java          # AVL 树、优先队列、字典
│   ├── 2.0-*.java          # Assignment 2：扩展餐厅、VIP
│   ├── 2.5-*.java          # 哈希表、Set 实现
│   ├── 3.0-*.java          # Assignment 3：团队、菜单、依赖
│   ├── 3.5-*.java          # Trie、订单、优先队列 v2
│   ├── 4-*.java            # Assignment 4：分类、套餐、图
│   └── basicDS/            # 核心数据结构（队列、栈、列表）
├── docs/                   # Assignment 说明与功能介绍
└── pom.xml
```

## 实现的数据结构

| 数据结构 | 文件 |
|----------|------|
| 队列 | `basicDS/LinkedListQueue.java` |
| 栈 | `basicDS/BoundedStack.java` |
| 优先队列 | `1.5-priorityQueue.java`, `3.5-priorityQueue.java` |
| AVL 树 | `1.5-AVLTree.java` |
| 哈希表 | `2.5-HashTable.java` |
| 集合 | `2.5-Set.java`, `2.5-SimpleSet.java` |
| 前缀树（Trie） | `3.5-Standard_Trie.java` |
| 有向图 | `3.0-Dependency.java` |

## 构建

```bash
mvn clean compile
```

## 作者

**Tiger（李庆明）**  
数据结构毕业设计  
考文垂大学 → UCL 数据科学与机器学习硕士（2026）
