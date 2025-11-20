/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package myPackage_Sorting;

/**
 *
 * @author callo
 */
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] random = {64, 34, 25, 12, 22, 11, 90};
        int[] nearly = {1, 2, 3, 5, 4, 6, 7};
        int[] reversed = {9, 8, 7, 6, 5, 4, 3};

        Sorter sorter = new Sorter();

        // ---------- BUBBLE ----------
        System.out.println("=== BUBBLE SORT ===");
        test(sorter, random.clone());
        test(sorter, nearly.clone());
        test(sorter, reversed.clone());

        // ---------- INSERTION ----------
        System.out.println("\n=== INSERTION SORT ===");
        testInsertion(sorter, random.clone());
        testInsertion(sorter, nearly.clone());
        testInsertion(sorter, reversed.clone());

        // ---------- SELECTION ----------
        System.out.println("\n=== SELECTION SORT ===");
        testSelection(sorter, random.clone());
        testSelection(sorter, nearly.clone());
        testSelection(sorter, reversed.clone());
    }

    public static void test(Sorter s, int[] arr) {
        System.out.println("Before: " + Arrays.toString(arr));
        s.bubbleSort(arr);
        System.out.println("After: " + Arrays.toString(arr));
        System.out.println("Comparisons: " + s.comparisons + " | Swaps: " + s.swaps + "\n");
    }

    public static void testInsertion(Sorter s, int[] arr) {
        System.out.println("Before: " + Arrays.toString(arr));
        s.insertionSort(arr);
        System.out.println("After: " + Arrays.toString(arr));
        System.out.println("Comparisons: " + s.comparisons + " | Shifts: " + s.swaps + "\n");
    }

    public static void testSelection(Sorter s, int[] arr) {
        System.out.println("Before: " + Arrays.toString(arr));
        s.selectionSort(arr);
        System.out.println("After: " + Arrays.toString(arr));
        System.out.println("Comparisons: " + s.comparisons + " | Swaps: " + s.swaps + "\n");
    }
}
