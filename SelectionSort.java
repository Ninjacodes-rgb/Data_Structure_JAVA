package BubbleSort;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {3, 4, 2, 1, 5};
        // Start with row=length, col=0, maxIndex=0
        selection(arr, arr.length, 0, 0);
        System.out.println(Arrays.toString(arr));
    }

    static void selection(int[] arr, int r, int c, int max) {
        // Base Condition: If we have 0 items left to sort, stop.
        if (r == 0) {
            return;
        }

        // Inner Loop Logic: Iterate through the array to find the max element
        if (c < r) {
            // Change 1: Comparison Logic
            // We want to find the largest element to move to the end.
            // So if current element > current max, update the max index.
            if (arr[c] > arr[max]) {
                selection(arr, r, c + 1, c);
            } else {
                // Change 2: 'else' block needed
                // If we don't find a new max, we still need to move to the next column
                // while keeping the old max.
                selection(arr, r, c + 1, max);
            }
        } else {
            // Outer Loop Logic: Swap and Reduce Range
            int temp = arr[max];
            arr[max] = arr[r - 1];
            arr[r - 1] = temp;

            // Change 3: Syntax Fix
            // You forgot to pass the 'arr' in the recursive call
            selection(arr, r - 1, 0, 0);
        }
    }
}