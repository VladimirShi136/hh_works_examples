package com.hh.works.examples;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/**
 * Тестовый класс для ExampleFunc
 * @author vladimir_shi
 * @since 14.03.2026
 */

class ExampleFuncTest {

    @Test
    @DisplayName("Тест 1: Обычный случай с последовательными дубликатами")
    void testRemoveConsecutiveDuplicates() {
        int[] input = {1, 1, 2, 2, 3};
        int[] expected = {1, 2, 3};
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    @Test
    @DisplayName("Тест 2: Дубликаты в конце массива")
    void testDuplicatesAtEnd() {
        int[] input = {1, 2, 3, 3, 3};
        int[] expected = {1, 2, 3};
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    @Test
    @DisplayName("Тест 3: Дубликаты в начале массива")
    void testDuplicatesAtStart() {
        int[] input = {1, 1, 1, 2, 3};
        int[] expected = {1, 2, 3};
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    @Test
    @DisplayName("Тест 4: Массив без дубликатов")
    void testNoDuplicates() {
        int[] input = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    @Test
    @DisplayName("Тест 5: Массив с одним элементом")
    void testSingleElement() {
        int[] input = {42};
        int[] expected = {42};
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    @Test
    @DisplayName("Тест 6: Пустой массив")
    void testEmptyArray() {
        int[] input = {};
        int[] expected = {};
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    @Test
    @DisplayName("Тест 7: Все элементы одинаковые")
    void testAllSame() {
        int[] input = {7, 7, 7, 7, 7};
        int[] expected = {7};
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    @Test
    @DisplayName("Тест 8: Чередующиеся дубликаты")
    void testAlternatingDuplicates() {
        int[] input = {0, 0, 1, 1, 0};
        int[] expected = {0, 1, 0};
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    @Test
    @DisplayName("Тест 9: Отрицательные числа")
    void testNegativeNumbers() {
        int[] input = {-1, -1, -2, -2, -3};
        int[] expected = {-1, -2, -3};
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    @Test
    @DisplayName("Тест 10: Сложный случай с нулями")
    void testComplexWithZeros() {
        int[] input = {0, 0, 0, 1, 1, 0, 0, 2};
        int[] expected = {0, 1, 0, 2};
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    // Альтернативный вариант с параметризованными тестами
    @ParameterizedTest
    @MethodSource("provideTestCases")
    @DisplayName("Параметризованный тест всех случаев")
    void testWithParameterized(int[] input, int[] expected) {
        assertArrayEquals(expected, ExampleFunc.removeDuplicateNumbers(input));
    }

    private static Stream<Arguments> provideTestCases() {
        return Stream.of(
                Arguments.of(new int[]{1, 1, 2, 2, 3}, new int[]{1, 2, 3}),
                Arguments.of(new int[]{1, 2, 3, 3, 3}, new int[]{1, 2, 3}),
                Arguments.of(new int[]{1, 1, 1, 2, 3}, new int[]{1, 2, 3}),
                Arguments.of(new int[]{1, 2, 3, 4, 5}, new int[]{1, 2, 3, 4, 5}),
                Arguments.of(new int[]{42}, new int[]{42}),
                Arguments.of(new int[]{}, new int[]{}),
                Arguments.of(new int[]{7, 7, 7, 7, 7}, new int[]{7}),
                Arguments.of(new int[]{0, 0, 1, 1, 0}, new int[]{0, 1, 0}),
                Arguments.of(new int[]{-1, -1, -2, -2, -3}, new int[]{-1, -2, -3}),
                Arguments.of(new int[]{0, 0, 0, 1, 1, 0, 0, 2}, new int[]{0, 1, 0, 2})
        );
    }
}
