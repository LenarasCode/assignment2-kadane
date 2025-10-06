package metrics;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Lightweight performance tracker used to count elementary operations.
 * Useful for empirical comparison and instrumentation.
 *
 * Note: counts are approximate proxies for operations (useful for relative comparisons).
 */
public final class PerformanceTracker {

    private final AtomicLong comparisons = new AtomicLong(0);
    private final AtomicLong arrayAccesses = new AtomicLong(0);
    private final AtomicLong assignments = new AtomicLong(0);
    private final AtomicLong loopIterations = new AtomicLong(0);
    private final long startTimeNs;
    private long endTimeNs = 0;

    public PerformanceTracker() {
        this.startTimeNs = System.nanoTime();
    }

    public void countComparison() { comparisons.incrementAndGet(); }
    public void countArrayAccess() { arrayAccesses.incrementAndGet(); }
    public void countAssignment() { assignments.incrementAndGet(); }
    public void countLoopIteration() { loopIterations.incrementAndGet(); }
    public void countMemoryAccess() { /* placeholder for memory-related counts */ }

    public void stop() { endTimeNs = System.nanoTime(); }

    public long getComparisons() { return comparisons.get(); }
    public long getArrayAccesses() { return arrayAccesses.get(); }
    public long getAssignments() { return assignments.get(); }
    public long getLoopIterations() { return loopIterations.get(); }

    public long getElapsedNs() {
        if (endTimeNs == 0) return System.nanoTime() - startTimeNs;
        return endTimeNs - startTimeNs;
    }

    @Override
    public String toString() {
        return String.format("time_ns=%d, comparisons=%d, array_accesses=%d, assignments=%d, loops=%d",
                getElapsedNs(), getComparisons(), getArrayAccesses(), getAssignments(), getLoopIterations());
    }
}
