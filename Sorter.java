/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myPackage_Sorting;

public class Sorter {

    public int comparisons;
    public int swaps;

    public Sorter() {
        comparisons = 0;
        swaps = 0;
    }

    public void resetCounts() {
        comparisons = 0;
        swaps = 0;
    }

    
    // BUBBLE SORT
    
    public void bubbleSort(int[] arr) {
        resetCounts();
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                comparisons++;
                if (arr[j] > arr[j + 1]) {
                    swaps++;
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

  
    // INSERTION SORT
    
    public void insertionSort(int[] arr) {
        resetCounts();

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++;
                if (arr[j] > key) {
                    arr[j + 1] = arr[j]; // shift
                    swaps++;
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
    }

   
    // SELECTION SORT (ASCENDING)
   
    public void selectionSort(int[] arr) {
        resetCounts();
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;

            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }

            swaps++;
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    
    // SELECTION SORT (DESCENDING)
    public void selectionSortDescending(int[] arr) {
        resetCounts();
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i;

            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[j] > arr[maxIdx]) {
                    maxIdx = j;
                }
            }

            swaps++;
            int temp = arr[maxIdx];
            arr[maxIdx] = arr[i];
            arr[i] = temp;
        }
    }
}
