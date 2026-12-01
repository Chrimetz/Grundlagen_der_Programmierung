package Uebungsblatt_05;

import java.util.HashMap;
import java.util.Scanner;

public class ArraysAnalysis {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int lengthOfArray;
        System.out.println("Geben Sie die Länge des Arrays ein: ");
        lengthOfArray = scanner.nextInt();
        int[] array = new int[lengthOfArray];
        for (int i = 0; i < lengthOfArray; i++) {
            System.out.println("Geben Sie das Element " + (i + 1) + " ein: ");
            array[i] = scanner.nextInt();
        }

        System.out.println("Contains duplicate: " + containsDuplicate(array));
        System.out.println("Duplicated entries: " + duplicatedEntry(array));
        System.out.println("Min: " + min(array));
        System.out.println("Max: " + max(array));
        System.out.println("Average: " + average(array));
        System.out.println("Above 3: " + above(array, max(array)));
        System.out.println("Position of 3: " + positionOf(array, max(array)));
    }

    public static int min(int[] array) {
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }

    public static int max(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    public static int average(int[] array) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        return sum / array.length;
    }

    public static int above(int[] array, int threshold) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > threshold) {
                count++;
            }
        }
        return count;
    }

    public static int positionOf(int[] array, int value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public static boolean containsDuplicate(int[] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static HashMap<Integer, Integer> duplicatedEntry(int[] array) {
        HashMap<Integer, Integer> duplicates = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    duplicates.put(array[i], duplicates.getOrDefault(array[i], 0) + 1);
                }
            }
        }
        return duplicates;
    }
}

