package dsa.algorithms.sorting;

import java.util.Arrays;

public class QuickSort {

    public static void main(String[] args) {
        int[] arr = new int[]{0, 3, 6, 7, 8, 4, 3, 2, 1, 5};
        sort(arr, 0 , arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    public static void sort(int[] arr, int left, int right){
        if(left < right){
            int pi = partition(arr, left, right);
            sort(arr, left, pi-1);
            sort(arr, pi+1, right);
        }
    }

    private static int partition(int[] arr, int left, int right){
        int[] sub =  Arrays.copyOfRange(arr, left, right);
        int pivot = arr[right];

        int i = left-1;

        for(int j = left; j < right; j++){
            if(arr[j] <= pivot){
                i++;
                int aux = arr[i];
                arr[i] = arr[j];
                arr[j] = aux;
            }
        }

        int aux  =  arr[i+1];
        arr[i+1] = arr[right];
        arr[right] = aux;

        return i+1;
    }
}
