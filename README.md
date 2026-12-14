# Algorithms

## Purpose

This project demonstrates three algorithmic topics through Java implementations: Backtracking, Floyd's Cycle Detection and RSA encryption.

The project uses Java 17 and can be opened in IntelliJ IDEA.

## Running the Project

| Class | Purpose |
|---|---|
| `Main.java` | Runs the maze solver and cycle detection demonstrations |
| `RSATest.java` | Runs the RSA algorithm tests |
| `RSAMessenger.java` | Opens the interactive RSA Secret Messenger |

## 1. Backtracking

Backtracking uses recursion to explore possible solutions. If a path does not lead to the goal, the algorithm removes the current cell from the path and returns to the previous recursive call.

The maze is represented by a two dimensional array.

| Value | Meaning |
|---|---|
| 0 | Wall |
| 1 | Walkable cell |
| 3 | Goal |

A separate `path` array stores the current route and prevents revisiting cells already on that route.

The algorithm checks boundaries, validates the cell, marks the path and recursively explores down, right, up and left. If none of these directions succeeds, the cell is removed from the path.

### Result

The algorithm successfully found a route from (0, 0) to (5, 5).

```text
Solution found!
* # . . . #
* * * # . #
# # * # . .
# * * . # .
# * # # # .
# * * * * G
```

`*` represents the solution, `#` represents a wall, `.` represents an unused walkable cell and `G` represents the goal.

### Complexity

For a square maze with side length N:

| Case | Complexity |
|---|---|
| Best case for opposite corners | O(N) |
| Worst case upper bound | O(4^(N²)) |
| Auxiliary space | O(N²) |

The worst case is exponential because cells can be explored again through different paths. The path array and recursive call stack require O(N²) space.

Backtracking finds a valid route but does not guarantee the shortest route.

## 2. Floyd's Cycle Detection

The space station is represented as a singly linked structure where each room has a reference to its next room.

Floyd uses two pointers. The slow pointer moves one node at a time, while the fast pointer moves two nodes. If they meet after moving, a cycle has been detected.

### Cycle Detection

The route is A → B → C → D → E → C.

| Iteration | Slow | Fast |
|---|---|---|
| Start | A | A |
| 1 | B | C |
| 2 | C | E |
| 3 | D | D |

### Finding the Cycle Entry

The slow pointer returns to A. Both pointers then move one node at a time until they meet again.

| Iteration | Slow | Fast |
|---|---|---|
| Start | A | D |
| 1 | B | E |
| 2 | C | C |

The cycle length is calculated by traversing the cycle once from the meeting point. The tail length is the number of steps from the head to the cycle entry.

| Property | Result |
|---|---|
| Meeting point | D |
| Cycle entry | C |
| Cycle length | 3 |
| Tail length | 2 |

### Test Cases

| Test | Result |
|---|---|
| Station with cycle | Cycle detected |
| Station with exit through F | No cycle |
| Empty route | No cycle |
| Self loop | Cycle length 1, tail length 0 |
| Different nodes with the same name | No cycle |
| Even route without cycle | No cycle |
| Odd route without cycle | No cycle |

Nodes are compared by reference rather than by name. The fast pointer is checked before moving to avoid a `NullPointerException`.

### Floyd vs HashSet

A second implementation uses a HashSet to remember visited nodes. When a node is encountered again, it is the cycle entry.

Both algorithms were tested on the same station containing 1000000 rooms.

| Property | Floyd | HashSet |
|---|---:|---:|
| Execution time | 27.0873 ms | 268.7347 ms |
| Cycle entry | Room 400000 | Room 400000 |
| Cycle length | 600000 | 600000 |
| Tail length | 400000 | 400000 |
| Time complexity | O(n) | O(n) expected |
| Auxiliary space | O(1) | O(n) |

Floyd was approximately 9.92 times as fast in this measurement. Both algorithms have linear time complexity, but HashSet stores references to all visited rooms, while Floyd only needs a fixed number of references and counters.

The execution times are from one measurement after warmup. Memory complexity is compared theoretically, not measured in bytes.

### Limitations

Floyd requires each node to have one fixed successor or no successor. If a room has multiple possible exits, the route is no longer uniquely determined. Floyd cannot directly detect arbitrary cycles in such a graph.

## 3. RSA Secret Messenger

The RSA application demonstrates asymmetric encryption through communication between Alice, Bob and Eva.

The RSA calculations are implemented separately from the Java Swing interface.

| Class | Responsibility |
|---|---|
| `RSA.java` | Key generation, encryption and decryption |
| `RSAMessenger.java` | Interactive graphical interface |
| `RSATest.java` | Automated checks of the RSA calculations |

### Key Generation

| Variable | Meaning |
|---|---|
| p, q | Two different prime numbers |
| n | p × q |
| φ(n) | (p − 1) × (q − 1) |
| e | Public exponent, coprime with φ(n) |
| d | Private exponent, modular inverse of e modulo φ(n) |

The public key consists of (n, e), while the private key consists of (n, d).

### Communication Process

| Step | Action |
|---|---|
| 1 | Bob generates a public and private key |
| 2 | Bob shares his public key with Alice |
| 3 | Alice encrypts her message and sends the ciphertext |
| 4 | Eva intercepts the ciphertext and knows the public key |
| 5 | Bob decrypts the message with his private key |

Encryption: `c = m^e mod n`

Decryption: `m = c^d mod n`

Messages are converted into UTF-8 bytes before encryption, allowing the implementation to handle Danish characters as well.

### Implemented Algorithms

| Algorithm | Purpose |
|---|---|
| Euclidean Algorithm | Calculates the greatest common divisor |
| Extended Euclidean Algorithm | Calculates the modular inverse |
| Modular Exponentiation | Calculates modular powers efficiently |

Modular exponentiation uses repeated squaring and requires O(log k) modular multiplication steps for an exponent k.

### Test Results

All 13 automated checks passed.

| Functionality | Result |
|---|---|
| Greatest common divisor | Passed |
| Modular inverse | Passed |
| Modular exponentiation | Passed |
| Key generation and validation | Passed |
| Encryption and decryption of text and numbers | Passed |
| Danish characters | Passed |
| Empty message | Passed |

### Security Limitations

This is an educational implementation. It uses small prime numbers, ordinary random number generation and RSA without padding. It is not suitable for real secure communication. Eva's restricted view demonstrates the intended roles, not actual resistance to attacks.

## 4. Visualization and Completion Status

| Topic | Current Status |
|---|---|
| Backtracking | Implemented and verified through console output |
| Floyd | Implemented and verified, including console iteration tables |
| RSA algorithms | Implemented, all 13 checks passed |
| RSA graphical interface | Implemented, manual interaction still to be verified |
| Previous RSA implementation | Reuse requirement still to be verified |
| Floyd screenshots or video | Still to be captured |

The Backtracking visualization can optionally be extended to show the current path, rejected moves and recursive call stack. The existing Floyd console output already shows pointer movements, cycle entry and cycle length calculations.

## Conclusion

The project demonstrates recursive problem solving, cycle detection with different memory requirements and the mathematical foundations of asymmetric encryption.

The results show how algorithm design affects correctness, execution time and auxiliary space. All three core implementations have been successfully test run. The remaining work is to verify the RSA interface and reuse requirement, and capture the required Floyd demonstration evidence.
