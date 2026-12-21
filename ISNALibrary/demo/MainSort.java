package demo;

import sorting.BubbleSort;
import sorting.InsertionSort;
import sorting.MergeSort;
import sorting.QuickSort;
import sorting.SelectionSort;
import sorting.ShellSort;

import java.util.Arrays;
import java.util.Random;

public class MainSort {

    public static void main(String[] args) {
        Integer[] data = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Data awal : " + Arrays.toString(data));

        Integer[] a = data.clone();
        BubbleSort.sort(a);
        System.out.println("Bubble    : " + Arrays.toString(a));

        a = data.clone();
        SelectionSort.sort(a);
        System.out.println("Selection : " + Arrays.toString(a));

        a = data.clone();
        InsertionSort.sort(a);
        System.out.println("Insertion : " + Arrays.toString(a));

        a = data.clone();
        ShellSort.sort(a);
        System.out.println("Shell     : " + Arrays.toString(a));

        a = data.clone();
        MergeSort.sort(a);
        System.out.println("Merge     : " + Arrays.toString(a));

        a = data.clone();
        QuickSort.sort(a);
        System.out.println("Quick     : " + Arrays.toString(a));

        Random rnd = new Random(42);
        Integer[] big = new Integer[1000];
        for (int i = 0; i < big.length; i++) {
            big[i] = rnd.nextInt(10000);
        }
        Integer[] expected = big.clone();
        Arrays.sort(expected);

        Integer[] test = big.clone();
        QuickSort.sort(test);
        System.out.println("QuickSort cocok dengan Arrays.sort(): " + Arrays.equals(test, expected));
    }
}