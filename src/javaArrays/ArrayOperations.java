package javaArrays;

import java.util.Random;

public class ArrayOperations {

    public void initializeAndPrint(int[] array) {
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(100) + 1;
        }
        System.out.print("Array Elements: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public int findMaxIndex(int[] array) {
        if (array.length == 0) return -1;
        int maxIndex = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > array[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    public void bubbleSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    public int search(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        ArrayOperations ops = new ArrayOperations();
        int[] numbers = new int[10];

        ops.initializeAndPrint(numbers);

        int maxIdx = ops.findMaxIndex(numbers);
        System.out.println("Maximum Value: " + numbers[maxIdx] + " found at Index: " + maxIdx);

        int targetValue = numbers[3];
        int searchIdx = ops.search(numbers, targetValue);
        System.out.println("Searching for " + targetValue + " | Found at Index: " + searchIdx);

        ops.bubbleSort(numbers);
        System.out.print("Sorted Array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}