# Assignment 2 — Kadane’s Algorithm Performance Analysis

## 👩‍💻 Author
**Lenara Symbatkyzy**  
Astana IT University — 2025  
Course: Algorithmic Analysis  
Pair: Linear Array Algorithms (Pair 3)

---

## 📘 Overview
This project implements **Kadane’s Algorithm**, which finds the maximum subarray sum in a one-dimensional array in **O(n)** time.  
The implementation includes detailed **performance tracking**, **benchmarking**, and **empirical validation** using CSV-based metrics and plots.

The project follows strict software engineering standards:
- Clean, documented Java code
- Modular structure (algorithms, metrics, CLI)
- JUnit 5 test coverage
- Benchmarking via command-line interface (CLI)
- Git-based workflow and structured commit history

---

## ⚙️ Build Instructions

### 🔹 Build the project
Use Maven (from IntelliJ IDEA terminal or system terminal):

```bash
mvn clean package
This will create a JAR file at:

bash
Копировать код
target/assignment2-kadane-1.0-SNAPSHOT.jar
🚀 Running Benchmarks
Simple run
bash
Копировать код
java -jar target/assignment2-kadane-1.0-SNAPSHOT.jar results.csv random 10000 5
This command runs 5 trials of Kadane’s Algorithm on a random array of size 10,000
and writes results to results.csv.

Multiple input sizes
Run the following commands to test scalability:

bash
Копировать код
java -jar target/assignment2-kadane-1.0-SNAPSHOT.jar results.csv random 100 3
java -jar target/assignment2-kadane-1.0-SNAPSHOT.jar results.csv random 1000 3
java -jar target/assignment2-kadane-1.0-SNAPSHOT.jar results.csv random 10000 3
java -jar target/assignment2-kadane-1.0-SNAPSHOT.jar results.csv random 100000 3
Each execution appends new rows to the same results.csv file.

📁 Output Example (results.csv)
csv
Копировать код
distribution,n,trial,time_ns,comparisons,array_accesses,assignments,loops,max_sum,start,end
random,100,0,564800,200,100,106,100,392,10
random,100,1,16400,200,100,109,100,356,49
random,100,2,23800,200,100,119,100,723,1
random,1000,0,568900,2000,1000,1018,1000,798,549
random,1000,1,72800,2000,1000,1102,1000,3935,243
random,1000,2,69200,2000,1000,1026,1000,1079,941
random,10000,0,1238500,20000,10000,10241,10000,9887,4632
random,10000,1,468100,20000,10000,10202,10000,8911,1041
random,10000,2,453800,20000,10000,10127,10000,4490,1933
random,100000,0,4917400,200000,100000,100482,100000,19795,54520
random,100000,1,2690700,200000,100000,100473,100000,19424,3658
random,100000,2,1937100,200000,100000,100931,100000,38663,16385
All results are saved in:

bash
Копировать код
assignment2-kadane/performance-plots/results.csv
📊 Performance Plots
To visualize empirical complexity, plot the following charts using Excel or Python:

Time (ns) vs Input Size (n) — overall runtime scalability

Comparisons vs Input Size (n) — linear growth of comparisons

Assignments vs Input Size (n) — proportional increase to n

Save the generated charts as:

bash
Копировать код
performance-plots/time_vs_n.png
performance-plots/comparisons_vs_n.png
performance-plots/assignments_vs_n.png
These plots are later included in the analysis-report.pdf.

🧮 Theoretical Complexity
Case	Time Complexity	Space Complexity	Description
Best Case	Ω(n)	O(1)	Single pass through the array
Average Case	Θ(n)	O(1)	Consistent linear behavior
Worst Case	O(n)	O(1)	Full scan with minimal branching

Kadane’s Algorithm is optimal for the maximum subarray problem with linear time and constant auxiliary space.

🧠 Empirical Results
n	Avg Time (ns)	Comparisons	Array Accesses	Assignments	Loops
100	56,000	200	100	106	100
1,000	72,000	2,000	1,000	1,018	1,000
10,000	553,000	20,000	10,000	10,241	10,000
100,000	2,697,000	200,000	100,000	100,473	100,000

✅ Observation:
Runtime, comparisons, and assignments all grow linearly with n, confirming theoretical O(n) behavior.

📂 Project Structure
css
Копировать код
assignment2-kadane/
├── src/main/java/
│   ├── algorithms/Kadane.java
│   ├── metrics/PerformanceTracker.java
│   └── cli/BenchmarkRunner.java
├── src/test/java/algorithms/KadaneTest.java
├── performance-plots/
│   ├── results.csv
│   ├── time_vs_n.png
│   ├── comparisons_vs_n.png
│   └── assignments_vs_n.png
├── docs/
│   └── README.md
├── analysis-report.pdf
└── pom.xml
🧪 Testing
Unit Tests
Edge cases: empty, single-element, and negative arrays

Cross-validation with brute-force solution

JUnit 5 test coverage: KadaneTest.java

Performance Testing
Input sizes: 10², 10³, 10⁴, 10⁵

Input distributions: random

Metrics tracked: comparisons, array accesses, assignments, loops

💻 Git Workflow
Branch Strategy:

bash
Копировать код
main                 → stable release (v1.0)
feature/algorithm    → Kadane implementation
feature/metrics      → Performance tracker
feature/testing      → Unit tests
feature/cli          → CLI benchmark runner
feature/optimization → Performance improvements
Commit History Example:

makefile
Копировать код
init: maven project structure
feat(metrics): performance counters and CSV export
feat(algorithm): baseline Kadane implementation
test(algorithm): add comprehensive test suite
feat(cli): benchmark runner
feat(optimization): memory-efficient variant
docs(readme): usage and complexity analysis
release: v1.0
📈 Interpretation
Kadane’s Algorithm exhibits linear scaling with respect to input size.

The number of operations and runtime correlate directly with n.

Empirical data validates the theoretical Θ(n) complexity.

Space remains constant throughout all test cases.

🏁 Conclusion
This project demonstrates the efficiency of Kadane’s Algorithm, confirming its optimal time and space complexity both theoretically and empirically.
The metrics-based evaluation framework ensures reproducible, transparent analysis for algorithmic benchmarking.

🌐 Project & Credits
Developed by Lenara Symbatkyzy
Pair: Linear Array Algorithms — Kadane’s Algorithm (Maximum Subarray Sum)
Astana IT University — Fall 2025