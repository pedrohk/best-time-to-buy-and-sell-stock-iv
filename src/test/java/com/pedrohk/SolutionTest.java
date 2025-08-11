package com.pedrohk;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void testExample1() {
        assertEquals(2, solution.maxProfit(2, new int[]{2, 4, 1}),
                "Test Case 1 Failed: k=2, prices=[2,4,1]");
    }

    @Test
    void testExample2() {
        assertEquals(7, solution.maxProfit(2, new int[]{3, 2, 6, 5, 0, 3}),
                "Test Case 2 Failed: k=2, prices=[3,2,6,5,0,3]");
    }

    @Test
    void testNoProfitPossible() {
        assertEquals(0, solution.maxProfit(2, new int[]{7, 6, 4, 3, 1}),
                "Test Case 3 Failed: No profit possible");
    }

    @Test
    void testSingleTransaction() {
        assertEquals(4, solution.maxProfit(1, new int[]{1, 2, 3, 4, 5}),
                "Test Case 4 Failed: k=1, prices=[1,2,3,4,5]");
    }

    @Test
    void testLargeK_UnlimitedTransactions() {
        assertEquals(13, solution.maxProfit(100, new int[]{1, 3, 2, 8, 4, 9}),
                "Test Case 5 Failed: Large k, should use unlimited transactions logic");
    }

    @Test
    void testLargeK_AnotherExample() {
        assertEquals(8, solution.maxProfit(3, new int[]{3, 3, 5, 0, 0, 3, 1, 4}),
                "Test Case 6 Failed: k=3, prices=[3,3,5,0,0,3,1,4]");
    }

    @Test
    void testNoPrices() {
        assertEquals(0, solution.maxProfit(2, new int[]{}),
                "Test Case 7 Failed: Empty prices array");
    }

    @Test
    void testSmallestCase() {
        assertEquals(1, solution.maxProfit(1, new int[]{1, 2}),
                "Test Case 8 Failed: Smallest valid case");
    }

    @Test
    void testKEqualsZero() {
        assertEquals(0, solution.maxProfit(0, new int[]{1, 2, 3, 4, 5}),
                "Test Case 9 Failed: k=0");
    }
}