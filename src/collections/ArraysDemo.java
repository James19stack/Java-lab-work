package collections;

import java.util.Arrays;

// Arrays: fixed-size, ordered, indexed containers of a single type.
public class ArraysDemo {
    public static void main(String[] args) {
        int[] numbers = {5, 3, 9, 1, 7};

        System.out.println("Original     : " + Arrays.toString(numbers));
        System.out.println("Length       : " + numbers.length);
        System.out.println("Element at 2 : " + numbers[2]);

        numbers[0] = 100; // arrays are mutable in content, fixed in size
        System.out.println("After update : " + Arrays.toString(numbers));

        int[] sorted = numbers.clone();
        Arrays.sort(sorted);
        System.out.println("Sorted copy  : " + Arrays.toString(sorted));

        // 2D array
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println("grid[1][2]   : " + grid[1][2]);

        // Iterate
        for (int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}
