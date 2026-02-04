package com.ontariotechu.sofe3980U;

import org.junit.Test;
import static org.junit.Assert.*;

public class BinaryTest {

    // ========== OR Function Tests ==========

    @Test
    public void testOrBothOnes() {
        Binary num1 = new Binary("1111");
        Binary num2 = new Binary("1111");
        Binary result = Binary.or(num1, num2);
        assertEquals("1111", result.getValue());
    }

    @Test
    public void testOrBothZeros() {
        Binary num1 = new Binary("0000");
        Binary num2 = new Binary("0000");
        Binary result = Binary.or(num1, num2);
        assertEquals("0", result.getValue());
    }

    @Test
    public void testOrMixedValues() {
        Binary num1 = new Binary("1010");
        Binary num2 = new Binary("0101");
        Binary result = Binary.or(num1, num2);
        assertEquals("1111", result.getValue());
    }

    @Test
    public void testOrDifferentLengths() {
        Binary num1 = new Binary("11110000");
        Binary num2 = new Binary("1111");
        Binary result = Binary.or(num1, num2);
        assertEquals("11111111", result.getValue());
    }

    @Test
    public void testOrOneZero() {
        Binary num1 = new Binary("1010");
        Binary num2 = new Binary("0");
        Binary result = Binary.or(num1, num2);
        assertEquals("1010", result.getValue());
    }

    // ========== AND Function Tests ==========

    @Test
    public void testAndBothOnes() {
        Binary num1 = new Binary("1111");
        Binary num2 = new Binary("1111");
        Binary result = Binary.and(num1, num2);
        assertEquals("1111", result.getValue());
    }

    @Test
    public void testAndBothZeros() {
        Binary num1 = new Binary("0000");
        Binary num2 = new Binary("0000");
        Binary result = Binary.and(num1, num2);
        assertEquals("0", result.getValue());
    }

    @Test
    public void testAndMixedValues() {
        Binary num1 = new Binary("1010");
        Binary num2 = new Binary("0101");
        Binary result = Binary.and(num1, num2);
        assertEquals("0", result.getValue());
    }

    @Test
    public void testAndPartialMatch() {
        Binary num1 = new Binary("1100");
        Binary num2 = new Binary("1010");
        Binary result = Binary.and(num1, num2);
        assertEquals("1000", result.getValue());
    }

    @Test
    public void testAndDifferentLengths() {
        Binary num1 = new Binary("11110000");
        Binary num2 = new Binary("1111");
        Binary result = Binary.and(num1, num2);
        assertEquals("0", result.getValue());
    }

    // ========== Multiply Function Tests ==========

    @Test
    public void testMultiplyByZero() {
        Binary num1 = new Binary("1111");
        Binary num2 = new Binary("0");
        Binary result = Binary.multiply(num1, num2);
        assertEquals("0", result.getValue());
    }

    @Test
    public void testMultiplyByOne() {
        Binary num1 = new Binary("1010");
        Binary num2 = new Binary("1");
        Binary result = Binary.multiply(num1, num2);
        assertEquals("1010", result.getValue());
    }

    @Test
    public void testMultiplySmallNumbers() {
        Binary num1 = new Binary("11");
        Binary num2 = new Binary("10");
        Binary result = Binary.multiply(num1, num2);
        assertEquals("110", result.getValue());
    }

    @Test
    public void testMultiplyLargerNumbers() {
        Binary num1 = new Binary("101");
        Binary num2 = new Binary("11");
        Binary result = Binary.multiply(num1, num2);
        assertEquals("1111", result.getValue());
    }

    @Test
    public void testMultiplyIdenticalNumbers() {
        Binary num1 = new Binary("100");
        Binary num2 = new Binary("100");
        Binary result = Binary.multiply(num1, num2);
        assertEquals("10000", result.getValue());
    }
}