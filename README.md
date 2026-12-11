# ☕ Java — OOP, Design Patterns & Algorithms

My Java work from university (Software Engineering, group SE-2512), organised by course: object-oriented design,
the classic GoF design patterns, data structures and algorithms, and JDBC with PostgreSQL.
Everything compiles with **Java 21** and has no external dependencies except the PostgreSQL driver.

## ⭐ Highlights

### Design patterns — [`src/design_patterns`](src/design_patterns)

| Pattern | Project | Idea |
|---|---|---|
| **Builder** | [builder_workout_plans](src/design_patterns/builder_workout_plans) | Beginner and advanced workout plans built step by step by a director ([simpler first version](src/design_patterns/builder_weight_loss_plan)) |
| **Factory Method + Abstract Factory** | [factory_hero_equipment](src/design_patterns/factory_hero_equipment) | Weapons and full equipment sets for Elf and Orc heroes |
| **Template Method** | [template_method_payments](src/design_patterns/template_method_payments) | Payment gateways (Stripe, PayPal, crypto) share validation and differ in charging |
| **Facade** | [facade_flight_booking](src/design_patterns/facade_flight_booking) | Flight booking: pricing, seats, payment, loyalty, tickets and notifications behind one API |
| **Strategy** | [strategy_tower_defense](src/design_patterns/strategy_tower_defense) | Tower-defence turret that switches targeting strategy at runtime |
| **Visitor** | [visitor_space_station](src/design_patterns/visitor_space_station) | New operations over space-station modules without changing the module classes |

### Algorithm design and analysis — [`src/algorithm_design_and_analysis`](src/algorithm_design_and_analysis)

| Project | Topics |
|---|---|
| [closest_pair_drones](src/algorithm_design_and_analysis/closest_pair_drones) | Closest pair of points: brute force O(n²) vs divide and conquer O(n log n) |
| [priority_queue_hospital](src/algorithm_design_and_analysis/priority_queue_hospital) | Hospital waiting room: a priority queue four ways (array, sorted list, FIFO, **binary heap**) with a benchmark |
| [maze_escape_dsu](src/algorithm_design_and_analysis/maze_escape_dsu) | **Disjoint Set Union**, maze generation, iterative DFS, connected zones |
| [string_algorithms_patient_zero](src/algorithm_design_and_analysis/string_algorithms_patient_zero) | Edit distance, LCS, **KMP**, **Rabin–Karp**, DP on a tree, with timing benchmarks ([report](src/algorithm_design_and_analysis/string_algorithms_patient_zero/README.md)) |

### Algorithms and data structures — [`src/algorithms_and_data_structures`](src/algorithms_and_data_structures)

| Project | Topics |
|---|---|
| [recursion_stack_queue](src/algorithms_and_data_structures/recursion_stack_queue) | 11 recursion tasks (digits, prime check, factorial, power, GCD, …) and a bank menu built on `LinkedList`, `Stack` and `Queue` |
| [linked_list_bank_accounts](src/algorithms_and_data_structures/linked_list_bank_accounts) | My own **linked list** of bank accounts with a console menu |
| [sorting_and_searching](src/algorithms_and_data_structures/sorting_and_searching) | Bubble sort vs **quicksort** and linear search, with time measurements |
| [graph_bfs_dfs](src/algorithms_and_data_structures/graph_bfs_dfs) | Graphs: **BFS and DFS**, experiments on graph size |
| [dijkstra_shortest_path](src/algorithms_and_data_structures/dijkstra_shortest_path) | Weighted graph and **Dijkstra's shortest paths** |

### LeetCode — [`src/leetcode_tasks`](src/leetcode_tasks)

30+ solved problems grouped by topic: arrays, hashing, two pointers, sliding window, stack,
binary search, linked list, trees, dynamic programming and strings
([full list](src/leetcode_tasks/README.md)).

### OOP projects — [`src/OOP`](src/OOP)

Bank system (accounts, credit and savings, custom exceptions), library, hospital, shop, phones,
football clubs, pantry and recipes, a pet shelter, and university people (students, professors,
staff). Classes, inheritance, interfaces, polymorphism and custom exceptions.

### Database — [`src/database/jdbc_pet_repository`](src/database/jdbc_pet_repository)

CRUD for pets with **JDBC and PostgreSQL** (repository class). Connection settings are read from the
`DB_URL`, `DB_USER` and `DB_PASSWORD` environment variables.

## Repository structure

```
src/
├── design_patterns/                 # GoF design patterns, one project per pattern
├── algorithm_design_and_analysis/   # algorithm design: divide and conquer, heaps, DSU, string algorithms
├── algorithms_and_data_structures/  # recursion, linked lists, sorting, graphs, Dijkstra
├── database/                        # JDBC + PostgreSQL
├── OOP/                             # OOP projects
├── Collections/                     # ArrayList, LinkedList, Set practice + own linked list
├── leetcode_tasks/                  # 30+ LeetCode problems by topic (arrays, two pointers, stack, trees, DP, …)
├── HabitRoutine/                    # small console habit planner
├── Learn_java/                      # 69 beginner exercises (esep = "task")
└── draft/                           # experiments (incl. a Builder for pizza)
```

## How to run

Open the folder in IntelliJ IDEA (the `src` folder is the source root), or from the terminal:

```bash
# compile one package and run it, e.g. the Visitor pattern
javac -d out -sourcepath src src/design_patterns/visitor_space_station/*.java
java -cp out design_patterns.visitor_space_station.Main
```

## Skills

`Java 21` · `OOP` · `SOLID` · `GoF design patterns` · `data structures` · `recursion` · `sorting & searching` ·
`graphs (BFS/DFS, DSU)` · `dynamic programming` · `string algorithms (KMP, Rabin–Karp)` · `JDBC` · `PostgreSQL`

---
Author: **Urazbek Bek** · [More projects](https://github.com/astanaera04-ai)
