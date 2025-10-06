package algorithms;

import metrics.PerformanceTracker;
import java.util.Objects;

/**
 * Kadane's algorithm implementation with position tracking.
 * Throws IllegalArgumentException for null or empty arrays.

 * Complexity: O(n) time, O(1) auxiliary space.
 */
public final class Kadane {

    private Kadane() { /* utility class */ }

    public static final class Result {
        public final long maxSum;
        public final int startIndex; // inclusive
        public final int endIndex;   // inclusive

        public Result(long maxSum, int startIndex, int endIndex) {
            this.maxSum = maxSum;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
        }

        @Override
        public String toString() {
            return String.format("Result(maxSum=%d, start=%d, end=%d)", maxSum, startIndex, endIndex);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Result)) return false;
            Result r = (Result) o;
            return maxSum == r.maxSum && startIndex == r.startIndex && endIndex == r.endIndex;
        }

        @Override
        public int hashCode() {
            return Objects.hash(maxSum, startIndex, endIndex);
        }
    }

    /**
     * Compute maximum subarray sum and its position using Kadane's algorithm.
     *
     * @param arr   must be non-null and non-empty
     * @param tracker optional PerformanceTracker (perhaps null) to collect micro-metrics
     * @return Result containing the max sum and start/end indices (inclusive)
     * @throws IllegalArgumentException if arr is null or empty
     */
    public static Result maxSubarray(int[] arr, PerformanceTracker tracker) {
        if (arr == null) throw new IllegalArgumentException("Input array is null");
        if (arr.length == 0) throw new IllegalArgumentException("Input array is empty");

        if (tracker != null) tracker.countMemoryAccess(); // record reading length

        long maxSoFar = Long.MIN_VALUE;
        long maxEndingHere = 0;
        int start = 0, tempStart = 0, end = 0;

        for (int i = 0; i < arr.length; i++) {
            if (tracker != null) tracker.countLoopIteration();
            if (tracker != null) tracker.countArrayAccess();
            long val = arr[i];

            // Decide: start new subarray at i or extend existing
            if (tracker != null) tracker.countComparison();
            if (maxEndingHere + val < val) {
                if (tracker != null) tracker.countAssignment();
                maxEndingHere = val;
                tempStart = i;
            } else {
                if (tracker != null) tracker.countAssignment();
                maxEndingHere = maxEndingHere + val;
            }

            if (tracker != null) tracker.countComparison();
            if (maxSoFar < maxEndingHere) {
                if (tracker != null) tracker.countAssignment();
                maxSoFar = maxEndingHere;
                start = tempStart;
                end = i;
            }
        }

        return new Result(maxSoFar, start, end);
    }
}
