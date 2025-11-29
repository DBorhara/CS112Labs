package test;

import static org.junit.Assert.*;

import code.*;
import org.junit.Test;

/**
 * This class tests the methods from the classes in the 'code' package.
 *
 * <p>
 * You need to add test cases to the methods below for each, to fully cover all
 * branches in the
 * code.
 */
public class CodeTest {

    @Test
    public void testFizzBuzz() {
        FizzBuzz f = new FizzBuzz(); // Do not remove - counts for test coverage.
        // WRITE YOUR TESTS HERE
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(15));
        assertEquals("Fizz", FizzBuzz.fizzBuzz(6));
        assertEquals("Buzz", FizzBuzz.fizzBuzz(10));
        assertEquals("" + 11, FizzBuzz.fizzBuzz(11));
    }

    @Test
    public void testBinarySearch() {
        BinarySearch f = new BinarySearch(); // Do not remove - counts for test coverage.
        int[] array1 = new int[] { 1, 2, 3, 4, 5 };
        assertEquals(-1, BinarySearch.binarySearch(array1, 0));
        assertEquals(1, BinarySearch.binarySearch(array1, 2));
        assertEquals(4, BinarySearch.binarySearch(array1, 5));
    }

    @Test
    public void testIsPalindrome() {
        Palindrome p = new Palindrome(); // Do not remove - counts for test coverage.
        // WRITE YOUR TESTS HERE
        assertEquals(true, Palindrome.isPalindrome("racecar"));
        assertEquals(false, Palindrome.isPalindrome("bagel"));
        assertEquals(false, Palindrome.isPalindrome(null));
        assertEquals(true, Palindrome.isPalindrome("a"));
        assertEquals(true, Palindrome.isPalindrome(""));
        assertEquals(true, Palindrome.isPalindrome(" "));
    }

    @Test
    public void testFactorial() {
        Factorial p = new Factorial(); // Do not remove - counts for test coverage.
        // WRITE YOUR TESTS HERE
        assertEquals(-1, Factorial.factorial(-5));
        assertEquals(1, Factorial.factorial(0));
        assertEquals(1, Factorial.factorial(1));
        assertEquals(24, Factorial.factorial(4));
        assertEquals(120, Factorial.factorial(5));
    }

    @Test
    public void testMaxInArray() {
        MaxInArray p = new MaxInArray(); // Do not remove - counts for test coverage.
        // WRITE YOUR TESTS HERE
        int[] emptyArray = new int[] {};
        assertEquals(Integer.MIN_VALUE, MaxInArray.maxInArray(emptyArray));
        int[] oneElementArray = new int[] { 1 };
        assertEquals(1, MaxInArray.maxInArray(oneElementArray));
        int[] negativeArray = new int[] { -1, -2, -3, -4 };
        assertEquals(-1, MaxInArray.maxInArray(negativeArray));
        int[] positiveArray = new int[] { 1, 2, 3, 4, 5 };
        assertEquals(5, MaxInArray.maxInArray(positiveArray));
        int[] numbersArray = new int[] {-2,-1,0,1,2};
        assertEquals(2, MaxInArray.maxInArray(numbersArray));
    }
}
