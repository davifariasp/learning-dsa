package dsa.algorithms.sorting;

import java.util.Arrays;

public class BubbleSort {

    public static void main(String[] args) {
        asc(new int[]{4, 6, 7, 3, 2, 1 });
        desc(new int[]{4, 6, 7, 3, 2, 1 });

        //casos que já estão ordenados
        asc(new int[]{1, 2, 3, 4, 5});
        desc(new int[]{5, 4, 3, 2, 1});
    }

    public static void asc(int[] arr) {

        // NOTE: bubble sorint asc
        // a cada iteração eu comparo o indice atual
        // com os demais indices e faço a troca de pos
        // caso o indice percorrido seja MAIOR que o atual

        for (int i = 0; i < arr.length - 1; i++) {
            boolean isSorted = true;
            System.out.println("Durante: " + Arrays.toString(arr));

            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    isSorted = false;
                    int aux = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = aux;
                }
            }
            if (isSorted) {
                System.out.println("Final: " + Arrays.toString(arr) + "\n-----");
                return;
            }
        }

        System.out.println("Final: " + Arrays.toString(arr) + "\n-----");


    }

    public static void desc(int[] arr) {

        // NOTE: bubble sorting desc
        // a cada iteração eu comparo o indice atual
        // com os demais indices e faço a troca de pos
        // caso o indice percorrido seja MENOR que o atual

        for (int i = 0; i < arr.length - 1; i++) {
            boolean isSorted = true;
            System.out.println("Durante: " + Arrays.toString(arr));

            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    isSorted = false;
                    int aux = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = aux;
                }
            }

            if (isSorted) {
                System.out.println("Final: " + Arrays.toString(arr) + "\n-----");
                return;
            }
        }

        System.out.println("Final: " + Arrays.toString(arr) + "\n-----");
    }
}
