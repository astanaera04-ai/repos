# Algorithm design and analysis

Four assignments, each a small story around a classic algorithmic technique, with time measurements.

| Folder | Story | Techniques |
|---|---|---|
| [closest_pair_drones](closest_pair_drones) | Find the two drones in a light show that are closest to colliding | Closest pair of points: brute force O(n²) vs divide and conquer O(n log n) |
| [priority_queue_hospital](priority_queue_hospital) | Serve hospital patients by urgency | Priority queue as an array, a sorted list, a FIFO queue and a **binary heap**, with a benchmark |
| [maze_escape_dsu](maze_escape_dsu) | Generate a maze and find which zones are connected | **Disjoint Set Union** (union–find), iterative DFS, minimum spanning tree |
| [string_algorithms_patient_zero](string_algorithms_patient_zero) | Trace an outbreak back to patient zero from DNA strains | Edit distance, LCS, **KMP**, **Rabin–Karp**, dynamic programming on a tree ([report](string_algorithms_patient_zero/README.md)) |

The programs that read input files (`maze_escape_dsu`, `string_algorithms_patient_zero`) are run from their own
folder so that `data/` is found.
