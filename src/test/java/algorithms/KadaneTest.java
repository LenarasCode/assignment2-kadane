package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Kadane algorithm.
 */
public class KadaneTest {

    @Test
    public void testEmptyThrows() {
        assertThrows(IllegalArgumentException.class, () -> Kadane.maxSubarray(new int[]{}, null));
    }

    @Test
    public void testNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> Kadane.maxSubarray(null, null));
    }

    @Test
    public void testSingleElement() {
        Kadane.Result r = Kadane.maxSubarray(new int[]{42}, null);
        assertEquals(42L, r.maxSum);
        assertEquals(0, r.startIndex);
        assertEquals(0, r.endIndex);
    }

    @Test
    public void testAllNegative() {
        int[] a = {-5, -1, -8, -3};
        Kadane.Result r = Kadane.maxSubarray(a, null);
        assertEquals(-1L, r.maxSum);
        assertEquals(1, r.startIndex);
        assertEquals(1, r.endIndex);
    }

    @Test
    public void testMixedExample() {
        int[] a = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        Kadane.Result r = Kadane.maxSubarray(a, null);
        assertEquals(6L, r.maxSum); // subarray [4,-1,2,1]
        assertEquals(3, r.startIndex);
        assertEquals(6, r.endIndex);
    }

    @Test
    public void testAllPositive() {
        int[] a = {1, 2, 3, 4};
        Kadane.Result r = Kadane.maxSubarray(a, null);
        assertEquals(10L, r.maxSum);
        assertEquals(0, r.startIndex);
        assertEquals(3, r.endIndex);
    }

    @Test
    public void testWithTracker() {
        int[] a = {1, -2, 3};
        PerformanceTracker t = new PerformanceTracker();
        Kadane.Result r = Kadane.maxSubarray(a, t);
        t.stop();
        assertEquals(3L, r.maxSum);
        assertTrue(t.getComparisons() >= 1);
        assertTrue(t.getArrayAccesses() >= 1);
    }
}
