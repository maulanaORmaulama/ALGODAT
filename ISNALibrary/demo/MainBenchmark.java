package demo;

import java.util.Random;
import sorting.BubbleSort;
import sorting.InsertionSort;
import sorting.MergeSort;
import sorting.QuickSort;
import sorting.SelectionSort;
import sorting.ShellSort;

public class MainBenchmark {

    public static void main(String[] args) {
        int[] sizes = {1000, 10000, 100000};

        System.out.printf("%-14s %-12s %-12s %-12s%n", "Algoritma", "n=1000", "n=10000", "n=100000");

        String[] names = {"BubbleSort", "SelectionSort", "InsertionSort", "ShellSort", "MergeSort", "QuickSort"};
        for (String name : names) {
            System.out.printf("%-14s", name);
            for (int n : sizes) {
                if (name.equals("BubbleSort") && n > 10000
                        || name.equals("SelectionSort") && n > 10000
                        || name.equals("InsertionSort") && n > 10000) {
                    System.out.printf(" %-12s", "skip");
                    continue;
                }
                Integer[] data = randomArray(n);
                long start = System.nanoTime();
                runSort(name, data);
                long elapsed = System.nanoTime() - start;
                System.out.printf(" %-12s", (elapsed / 1_000_000) + " ms");
            }
            System.out.println();
        }
    }

    private static Integer[] randomArray(int n) {
        Random rnd = new Random(42);
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rnd.nextInt(1_000_000);
        }
        return arr;
    }

    private static void runSort(String name, Integer[] data) {
        switch (name) {
            case "BubbleSort" -> BubbleSort.sort(data);
            case "SelectionSort" -> SelectionSort.sort(data);
            case "InsertionSort" -> InsertionSort.sort(data);
            case "ShellSort" -> ShellSort.sort(data);
            case "MergeSort" -> MergeSort.sort(data);
            case "QuickSort" -> QuickSort.sort(data);
        }
    }
}