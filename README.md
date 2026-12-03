# ☕ Java — OOP, Design Patterns & Algorithms

My Java work from university (Software Engineering, group SE-2512): object-oriented design,
the classic GoF design patterns, data structures and algorithms, and JDBC with PostgreSQL.
Everything compiles with **Java 21** and has no external dependencies except the PostgreSQL driver.

## ⭐ Highlights

### Design patterns — `src/univ_assignments/SDP_*`

| Pattern | Project | Idea |
|---|---|---|
| **Builder** | [SDP_ASS_1](src/univ_assignments/SDP_ASS_1) | Beginner / advanced workout plans built step by step by a director |
| **Factory Method + Abstract Factory** | [SDP_ASS_2](src/univ_assignments/SDP_ASS_2) | Weapons and full equipment sets for Elf / Orc heroes |
| **Template Method** | [SDP_ASS_3](src/univ_assignments/SDP_ASS_3) | Payment gateways (Stripe, PayPal, Crypto) share validation, differ in charging |
| **Facade** | [SDP_ASS_4](src/univ_assignments/SDP_ASS_4) | Flight booking: pricing, seats, payment, loyalty, tickets and notifications behind one API |
| **Strategy** | [SDP_ASS_5](src/univ_assignments/SDP_ASS_5) | Tower-defence turret that switches targeting strategy at runtime |
| **Visitor** | [SDP_ASS_6](src/univ_assignments/SDP_ASS_6) | New operations over space-station modules without changing module classes |

### Algorithms — `src/univ_assignments/DAA_*`, `ADS_*`

| Project | Topics |
|---|---|
| [DAA_ASS_1 — Closest drones](src/univ_assignments/DAA_ASS_1) | Closest pair of points: brute force O(n²) vs divide & conquer O(n log n) |
| [DAA_ASS_2 — Hospital waiting room](src/univ_assignments/DAA_ASS_2) | Priority queue four ways (array, sorted list, FIFO, **binary heap**) + benchmark |
| [DAA_ASS_3 — Maze escape](src/univ_assignments/DAA_ASS_3) | **Disjoint Set Union**, maze generation, iterative DFS, connected zones |
| [DAA_ASS_4 — Patient Zero](src/univ_assignments/DAA_ASS_4) | Edit distance, LCS, **KMP**, **Rabin–Karp**, DP on a tree; timing benchmarks ([report](src/univ_assignments/DAA_ASS_4/README.md)) |
| [ADS_ASS_1](src/univ_assignments/ADS_ASS_1) | Recursion tasks (digits, factorial, Fibonacci, …) |
| [ADS_ASS_2](src/univ_assignments/ADS_ASS_2) | Own **linked list** of bank accounts with a console menu |
| [ADS_ASS_3](src/univ_assignments/ADS_ASS_3) | Bubble sort vs **quicksort** and linear search, with time measurements |
| [ADS_ASS_4](src/univ_assignments/ADS_ASS_4) | Graphs: **BFS & DFS**, experiments on graph size |
| [ADS_BONUS](src/univ_assignments/ADS_BONUS) | Weighted graph + **Dijkstra's shortest paths** |

### LeetCode — [`src/leetcode_tasks`](src/leetcode_tasks)

30+ solved problems grouped by topic: arrays, hashing, two pointers, sliding window, stack,
binary search, linked list, trees, dynamic programming and strings
([full list](src/leetcode_tasks/README.md)).

### OOP projects — `src/OOP`

Bank system (accounts, credit/savings, custom exceptions) · Library · Hospital · Shop · Phones ·
Football clubs · Pantry & recipes — classes, inheritance, interfaces, polymorphism and custom exceptions.

### Database — [`src/univ_assignments/postgr`](src/univ_assignments/postgr)

CRUD for pets with **JDBC + PostgreSQL** (repository class). Connection settings are read from the
`DB_URL`, `DB_USER` and `DB_PASSWORD` environment variables.

## Repository structure

```
src/
├── univ_assignments/  # graded university assignments (patterns, algorithms, DB)
├── OOP/               # OOP practice projects
├── Collections/       # ArrayList, LinkedList, Set practice + own linked list
├── leetcode_tasks/    # 30+ LeetCode problems by topic (arrays, two pointers, stack, trees, DP, …)
├── HabitRoutine/      # small console habit planner
├── Learn_java/        # 69 beginner exercises (esep = "task")
└── draft/             # experiments (incl. a Builder for pizza)
```

## How to run

Open the folder in IntelliJ IDEA (the `src` folder is the source root), or from the terminal:

```bash
# compile one package and run it, e.g. the Visitor pattern
javac -d out -sourcepath src src/univ_assignments/SDP_ASS_6/*.java
java -cp out univ_assignments.SDP_ASS_6.Main
```

## Skills

`Java 21` · `OOP` · `SOLID` · `GoF design patterns` · `data structures` · `recursion` · `sorting & searching` ·
`graphs (BFS/DFS, DSU)` · `dynamic programming` · `string algorithms (KMP, Rabin–Karp)` · `JDBC` · `PostgreSQL`

---
Author: **Urazbek Bek** · [More projects](https://github.com/astanaera04-ai)
