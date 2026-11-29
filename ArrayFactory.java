
// Author: Marcus Wiggs

import java.util.Scanner;

public class ArrayFactory {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Array Factory");

        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Array size must be positive.");
            input.close();
            return;
        }

        int[] numbers = new int[size];

        for (int i = 0; i < numbers.length; i++) {

            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        System.out.print("Original array: ");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();

        int result = sumWithoutLargest(numbers);

        System.out.println("Sum without largest: " + result);

        swapLargestSmallest(numbers);

        System.out.print("Array after swapping: ");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();

        System.out.println("Sum without largest after swapping: "
                + sumWithoutLargest(numbers));

        input.close();
    }

    /**
     * Calculates the sum of an integer array,
     * excluding one occurrence of its largest value.
     * Uses a single loop to calculate the sum
     * and identify the largest element.
     *
     * @param numbers non-empty array of integer values
     * @return sum of the array excluding the largest value
     */
    public static int sumWithoutLargest(int[] numbers) {

        int sum = 0;
        int largest = numbers[0];

        for (int i = 0; i < numbers.length; i++) {

            sum += numbers[i];

            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        return sum - largest;
    }

    /**
     * Finds and swaps the largest and smallest
     * elements in an integer array.
     * If duplicate values exist, the first
     * occurrence is selected.
     *
     * @param numbers non-empty array of integer values
     */
    public static void swapLargestSmallest(int[] numbers) {

        int largestIndex = 0;
        int smallestIndex = 0;

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > numbers[largestIndex]) {
                largestIndex = i;
            }

            if (numbers[i] < numbers[smallestIndex]) {
                smallestIndex = i;
            }
        }

        int temp = numbers[largestIndex];

        numbers[largestIndex] = numbers[smallestIndex];

        numbers[smallestIndex] = temp;
    }
}
