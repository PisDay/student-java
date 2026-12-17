package edu.course.lab01;

/**
 * Небольшие методы для первой лабораторной работы.
 */
public final class CourseToolkit {

    private CourseToolkit() {
        // Утилитарный класс не должен иметь экземпляров.
    }

    /**
     * Возвращает true, если число четное.
     */
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }
    /*
     * Проверяет, является ли число простым
     */
    public static boolean isPrime(int number) {
        if (number <= 2) {
            return false;
        }
        for (int divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    /*
     * Проверяет, является ли строка палиндромом
     */
    public static boolean isPalindrome(String text) {
    if (text == null) {
        throw new IllegalArgumentException("text must not be null");
    }
    // Убираем всё, кроме букв и цифр, и приводим к нижнему регистру
    String cleaned = text.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase();

    int left = 0;
    int right = cleaned.length() - 1;
    while (left < right) {
        if (cleaned.charAt(left) != cleaned.charAt(right)) {
            return false;
        }
        left++;
        right--;
    }
    return true;
}

    /*
     * Вычисляет среднее арифметическое элементов массива
     */
    public static double average(int[] values) {
        if (values == null || values.length == 0) {
            return 0.0; // Или можно выбросить исключение IllegalArgumentException
        }
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return (double) sum / values.length;
    }
     /*
     * Возвращает минимальный элемент массива
     * Для null или пустого массива выбрасывает IllegalArgumentException
     */
    public static int min(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("array must not be null or empty");
        }
        int min = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] < min) {
                min = values[i];
            }
        }
        return min;
    }

    /*
     * Возвращает максимальный элемент массива
     * Для null или пустого массива выбрасывает IllegalArgumentException
     */
    public static int max(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("array must not be null or empty");
        }
        int max = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > max) {
                max = values[i];
            }
        }
        return max;
    }
}
