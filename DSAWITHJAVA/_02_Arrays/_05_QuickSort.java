package _02_Arrays;

import java.util.Arrays;

public class _05_QuickSort {
        public static void init(int[] arr){
                for(int i=0;i<arr.length;i++){
                        arr[i]=(int)(Math.random()*10+1);
                }
        }
         private static void quickSort(int[] arr) {
        try {
            quickSort(arr, 0, arr.length - 1);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    private static void quickSort(int[] arr, int low , int high) throws InterruptedException {
        if (low >= high) {
            return;
        }
        int pivot = arr[low];
        System.out.println("pivot:" + pivot);
        int i = low + 1, j = high;
        while (i <= j) {

            while (i <= high && pivot > arr[i]) {
                i++;
            }
            if (i <= high) {
                System.out.println("found " + arr[i] + " greater than " + pivot);
            }
            while (j >= low && pivot < arr[j]) {
                j--;
            }
            if (j >= low) {
                System.out.println("found " + arr[j] + " less than " + pivot);
            }
            if (i < j) {
                swap(arr, i, j);
            }
        }
        swap(arr, low, j);
        System.out.println(Arrays.toString(arr));
        // Thread.sleep(4000);
        System.out.println("--------------------------------------");
        quickSort(arr, low, j - 1);
        quickSort(arr, j + 1, high);
    }

    static void swap(int arr[], int i, int j) {
        System.out.println("Swapping " + arr[i] + " with " + arr[j]);
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    



        public static void main(String[] args){
                // int arr[]=new int[10];
                // init(arr);
                 int arr[] = { 28, 55, 46, 38, 16, 89, 83, 30 };
                System.out.println("Before Sorting: "+ Arrays.toString(arr));
                quickSort(arr);
                 System.out.println("After Sorting: "+Arrays.toString(arr));
        }
}
