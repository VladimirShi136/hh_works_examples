package com.hh.works.examples;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс с функцией удаления последовательных дубликатов
 * @author vladimir_shi
 * @since 14.03.2026
 */

public class ExampleFunc {
    public static void main(String[] args) {
        int[] arrayFirst = {1, 1, 2, 2, 3};
        int[] arraySecond = {0, 0, 1, 1, 0};

        int[] resultArrayFirst = removeDuplicateNumbers(arrayFirst);
        int[] resultArraySecond = removeDuplicateNumbers(arraySecond);

        System.out.println("Результаты сжатия первого массива: " +
                java.util.Arrays.toString(resultArrayFirst));
        System.out.println("Результаты сжатия второго массива: " +
                java.util.Arrays.toString(resultArraySecond));
    }

    public static int[] removeDuplicateNumbers(int[] array) {
        if (array.length == 0) return new int[0];

        List<Integer> result = new ArrayList<>();
        result.add(array[0]);

        for (int i = 1; i < array.length; i++) {
            if (array[i] != array[i - 1]) {
                result.add(array[i]);
            }
        }

        int[] resultArray = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            resultArray[i] = result.get(i);
        }

        return resultArray;
    }
}