package cli;

import algorithms.Kadane;
import algorithms.Kadane.Result;
import metrics.PerformanceTracker;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

/**
 * Simple CLI benchmark runner for Kadane implementation.
 * Produces CSV with columns:
 * distribution,n,trial,time_ns,comparisons,array_accesses,assignments,loops,max_sum,start,end
 *
 * Usage:
 *   java -cp target/assignment2-kadane-1.0-SNAPSHOT.jar cli.BenchmarkRunner <output.csv> <distribution> <n> <trials>
 *
 * distribution: random | sorted | reversed | nearly-sorted | all-negative | all-positive | mixed
 *
 * Example:
 *   java -cp target/assignment2-kadane-1.0-SNAPSHOT.jar cli.BenchmarkRunner results.csv random 10000 5
 */
public class BenchmarkRunner {

    private static int[] generate(int n, String distribution, Random rnd) {
        int[] a = new int[n];
        switch (distribution) {
            case "random":
                for (int i = 0; i < n; i++) a[i] = rnd.nextInt(201) - 100; // -100..100
                break;
            case "all-positive":
                for (int i = 0; i < n; i++) a[i] = rnd.nextInt(100) + 1;
                break;
            case "all-negative":
                for (int i = 0; i < n; i++) a[i] = - (rnd.nextInt(100) + 1);
                break;
            case "sorted":
                for (int i = 0; i < n; i++) a[i] = i;
                break;
            case "reversed":
                for (int i = 0; i < n; i++) a[i] = n - i;
                break;
            case "nearly-sorted":
                for (int i = 0; i < n; i++) a[i] = i;
                for (int k = 0; k < Math.max(1, n / 100); k++) {
                    int i = rnd.nextInt(n), j = rnd.nextInt(n);
                    int t = a[i]; a[i] = a[j]; a[j] = t;
                }
                break;
            case "mixed":
                for (int i = 0; i < n; i++) a[i] = rnd.nextInt(100) - rnd.nextInt(100);
                break;
            default:
                throw new IllegalArgumentException("Unknown distribution: " + distribution);
        }
        return a;
    }

    private static void ensureHeader(File f) throws IOException {
        if (!f.exists() || f.length() == 0) {
            try (FileWriter fw = new FileWriter(f, true)) {
                fw.write("distribution,n,trial,time_ns,comparisons,array_accesses,assignments,loops,max_sum,start,end\n");
                fw.flush();
            }
        }
    }

    public static void main(String[] args) {
        if (args.length < 4) {
            System.err.println("Usage: java cli.BenchmarkRunner <output.csv> <distribution> <n> <trials>");
            System.err.println("distribution: random | sorted | reversed | nearly-sorted | all-negative | all-positive | mixed");
            System.exit(1);
        }

        String outPath = args[0];
        String distribution = args[1];
        int n = Integer.parseInt(args[2]);
        int trials = Integer.parseInt(args[3]);

        File outFile = new File(outPath);
        Random rnd = new Random(123456789);

        try {
            ensureHeader(outFile);
        } catch (IOException e) {
            System.err.println("Failed to create CSV header: " + e.getMessage());
            System.exit(2);
        }

        try (FileWriter fw = new FileWriter(outFile, true)) {
            for (int t = 0; t < trials; t++) {
                int[] arr = generate(n, distribution, rnd);
                PerformanceTracker tracker = new PerformanceTracker();
                Result res = Kadane.maxSubarray(arr, tracker);
                tracker.stop();

                String line = String.format("%s,%d,%d,%d,%d,%d,%d,%d,%d,%d\n",
                        distribution,
                        n,
                        t,
                        tracker.getElapsedNs(),
                        tracker.getComparisons(),
                        tracker.getArrayAccesses(),
                        tracker.getAssignments(),
                        tracker.getLoopIterations(),
                        res.maxSum,
                        res.startIndex,
                        res.endIndex
                );
                fw.write(line);
                fw.flush();
                System.out.print("."); // progress
            }
            System.out.println("\nBenchmark finished. Output: " + outFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("I/O error while writing CSV: " + e.getMessage());
            System.exit(3);
        } catch (IllegalArgumentException e) {
            System.err.println("Argument error: " + e.getMessage());
            System.exit(4);
        }
    }
}
