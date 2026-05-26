[中文版](./README_CN.md) | English

# 🍽️ Restaurant Management System

[![Java](https://img.shields.io/badge/Java-17-red.svg)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Maven-3.x-C71A36.svg)](https://maven.apache.org/)

An incremental Java project building a full-featured restaurant management system across 4 assignments, implementing core data structures from scratch.

---

## Evolution (4 Assignments)

### v1.0 — Basic Management
| System | Data Structure | Operations |
|--------|---------------|------------|
| Customer Queue | **Queue** | enqueue / dequeue / list all |
| Table Manager | **List** | check empty / assign / clean |
| Dish Washer | **Stack** (accumulator) | add dirty / clean |

### v2.0 — VIP & Priority
| System | Data Structure | Additions |
|--------|---------------|-----------|
| Customer Queue | **Priority Queue** | VIP priority lane (O(log n)) |
| Table Manager | List | capacity query, seat count, empty table IDs |
| Server List | **AVL Tree** | Server lookup, dictionary pattern |

### v3.0 — Groups & Menu
| System | Data Structure | Additions |
|--------|---------------|-----------|
| Customer Queue | Queue + PriorityQueue | Group creation, VIP groups |
| Menu Manager | **Trie** | Add dish, recommendations, order tracking, popularity ranking |
| Dependency Graph | **Directed Graph** | Dish relationships, cycle detection |

### v4.0 — Advanced Menu & Set Meals
| System | Data Structure | Additions |
|--------|---------------|-----------|
| Menu Manager | Trie + HashTable | Category management, subset queries |
| Meal Builder | **Graph + DFS** | Dish sequences, set meal generation, cycle detection |
| Category System | **HashTable + Set** | Category CRUD, dish-category membership |

---

## Project Structure

```
restaurant-management-system/
├── src/main/java/ds1/
│   ├── 1.0-*.java          # Assignment 1: Queue, Stack, basic restaurant
│   ├── 1.5-*.java          # AVL Tree, Priority Queue, Dictionary
│   ├── 2.0-*.java          # Assignment 2: Extended restaurant, VIP
│   ├── 2.5-*.java          # HashTable, Set implementations
│   ├── 3.0-*.java          # Assignment 3: Groups, Menu, Dependency
│   ├── 3.5-*.java          # Trie, Order, Priority Queue v2
│   ├── 4-*.java            # Assignment 4: Categories, Set meals, Graph
│   └── basicDS/            # Core data structures (Queue, Stack, List)
├── docs/                   # Assignment briefs & feature description
└── pom.xml
```

## Data Structures Implemented

| Data Structure | File |
|---------------|------|
| Queue | `basicDS/LinkedListQueue.java` |
| Stack | `basicDS/BoundedStack.java` |
| Priority Queue | `1.5-priorityQueue.java`, `3.5-priorityQueue.java` |
| AVL Tree | `1.5-AVLTree.java` |
| Hash Table | `2.5-HashTable.java` |
| Set | `2.5-Set.java`, `2.5-SimpleSet.java` |
| Trie | `3.5-Standard_Trie.java` |
| Directed Graph | `3.0-Dependency.java` |

## Build & Test

```bash
# Compile
mvn clean compile

# Run all unit tests (JUnit 5)
mvn test
```

## Why This Matters

This project proves you can **implement core data structures from scratch** — a staple of technical interviews at top tech companies. The 4-iteration evolution demonstrates incremental engineering thinking: start simple, add complexity, maintain test coverage.

## Author

**Tiger (Qingming Li)**  
Data Structures Capstone  
Coventry University → UCL Data Science & Machine Learning MSc (2026)
