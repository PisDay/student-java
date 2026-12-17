package edu.course.lab01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CourseToolkitTest {

    @Test
    void returnsTrueForEvenNumber() {
        boolean result = CourseToolkit.isEven(8);

        assertTrue(result);
    }

    @Test
    void returnsFalseForOddNumber() {
        boolean result = CourseToolkit.isEven(7);

        assertFalse(result);
    }
    
    // ТЕСТЫ ДЛЯ isPrime
    @Test
    void isPrime_ShouldReturnFalseForNumbersLessThanTwo() {
        assertFalse(CourseToolkit.isPrime(1), "Единица не является простым числом");
        assertFalse(CourseToolkit.isPrime(0), "Ноль не является простым числом");
        assertFalse(CourseToolkit.isPrime(-5), "Отрицательное число не может быть простым");
    }

    @Test
    void isPrime_ShouldReturnTrueForSmallPrimeNumbers() {
        assertFalse(CourseToolkit.isPrime(2), "2 - простое число");
        assertTrue(CourseToolkit.isPrime(3), "3 - простое число");
        assertTrue(CourseToolkit.isPrime(5), "5 - простое число");
    }

    @Test
    void isPrime_ShouldReturnTrueForLargePrimeNumbers() {
        assertTrue(CourseToolkit.isPrime(97), "97 - простое число");
        assertTrue(CourseToolkit.isPrime(7919), "7919 - простое число");
    }

    @Test
    void isPrime_ShouldReturnFalseForCompositeNumbers() {
        assertFalse(CourseToolkit.isPrime(4), "4 - составное");
        assertFalse(CourseToolkit.isPrime(9), "9 - составное");
        assertFalse(CourseToolkit.isPrime(100), "100 - составное");
    }

    // ТЕСТЫ ДЛЯ isPalindrome 
    @Test
    void isPalindrome_ShouldReturnTrueForSimplePalindromes() {
        assertTrue(CourseToolkit.isPalindrome("radar"));
        assertTrue(CourseToolkit.isPalindrome("level"));
        assertTrue(CourseToolkit.isPalindrome("madam"));
    }

    @Test
    void isPalindrome_ShouldReturnTrueForPalindromesWithSpacesAndCase() {
        assertTrue(CourseToolkit.isPalindrome("А роза упала на лапу Азора"));
        assertTrue(CourseToolkit.isPalindrome("Was it a car or a cat I saw"));
    }

    @Test
    void isPalindrome_ShouldReturnFalseForNonPalindromes() {
        assertFalse(CourseToolkit.isPalindrome("hello"));
        assertFalse(CourseToolkit.isPalindrome("java"));
        assertFalse(CourseToolkit.isPalindrome("12345"));
    }

    // ТЕСТЫ ДЛЯ average
    @Test
    void average_ShouldCalculateCorrectlyForRegularArray() { // Обычный 
        int[] values = {1, 2, 3, 4, 5};
        assertEquals(3.0, CourseToolkit.average(values), 0.0001);
    }

    @Test
    void average_ShouldCalculateCorrectlyForArrayWithNegativeNumbers() { // Отрицательный 
        int[] values = {-10, -20, -30, -40};
        assertEquals(-25.0, CourseToolkit.average(values), 0.0001);
    }

    @Test
    void average_ShouldReturnZeroForEmptyArray() { // Ошибочный
        int[] emptyArray = {};
        assertEquals(0.0, CourseToolkit.average(emptyArray), 0.0001);
    }
    
    @Test
    void average_ShouldReturnZeroForNullArray() { // Ошибочный 
        assertEquals(0.0, CourseToolkit.average(null), 0.0001);
    }

     // ТЕСТЫ ДЛЯ min
    @Test
    void min_ShouldReturnSmallestForRegularArray() {
        int[] values = {1, 2, 3, 4, 5};
        assertEquals(1, CourseToolkit.min(values));
    }

    @Test
    void min_ShouldReturnSmallestForUnsortedArray() {
        int[] values = {5, 1, 4, 2, 3};
        assertEquals(1, CourseToolkit.min(values));
    }

    // ТЕСТЫ ДЛЯ max
    @Test
    void max_ShouldReturnLargestForRegularArray() {
        int[] values = {1, 2, 3, 4, 5};
        assertEquals(5, CourseToolkit.max(values));
    }

    @Test
    void max_ShouldReturnLargestForUnsortedArray() {
        int[] values = {5, 1, 4, 2, 3};
        assertEquals(5, CourseToolkit.max(values));
}
}