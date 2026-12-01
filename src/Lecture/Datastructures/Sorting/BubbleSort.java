package Lecture.Datastructures.Sorting;

public class BubbleSort {
    public static void main(String[] args) {
        int[] array = {1, 10, 8, 4, 3, 0};
        bubbleSortWhile(array);
        printArray(array);
    }

    public static void bubbleSortWhile(int[] array) {
        int count = 0;
        boolean swapped;
        do {
            swapped = false;
            for (int j = 0; j < array.length - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // swap array[j] and array[j+1]
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
                count++;
                System.out.println("Vergleich " + (count) + ": " + array[j] + " und " + array[j + 1]);
                printArray(array);
            }
        } while (swapped);
    }

    public static void bubbleSort(int[] array) {
        int count = 0;
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length-1-i; j++) {
                if (array[j] > array[j + 1]) {
                    // swap array[j] and array[j+1]
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
                count++;
                System.out.println("Vergleich " + (count) + ": " + array[j] + " und " + array[j + 1]);
                printArray(array);
            }
        }
    }

    public static void printArray(int[] array) {
        for (int i : array) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
