import java.util.Arrays;

/**
 * Demonstrates merge sort for integer arrays.
 *
 * Time complexity: O(n log n) in all cases.
 * Auxiliary space: O(n).
 */
public class MergeSort {
    public static void sort(int[] values) {
        if (values == null || values.length < 2) {
            return;
        }
        int[] buffer = new int[values.length];
        mergeSort(values, buffer, 0, values.length - 1);
    }

    private static void mergeSort(int[] values, int[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }

        int middle = left + (right - left) / 2;
        mergeSort(values, buffer, left, middle);
        mergeSort(values, buffer, middle + 1, right);
        merge(values, buffer, left, middle, right);
    }

    private static void merge(int[] values, int[] buffer, int left, int middle, int right) {
        int i = left;
        int j = middle + 1;
        int k = left;

        while (i <= middle && j <= right) {
            if (values[i] <= values[j]) {
                buffer[k++] = values[i++];
            } else {
                buffer[k++] = values[j++];
            }
        }

        while (i <= middle) {
            buffer[k++] = values[i++];
        }
        while (j <= right) {
            buffer[k++] = values[j++];
        }

        for (int index = left; index <= right; index++) {
            values[index] = buffer[index];
        }
    }

    public static void main(String[] args) {
        int[] numbers = {38, 27, 43, 3, 9, 82, 10};
        sort(numbers);
        System.out.println(Arrays.toString(numbers));
    }
}
