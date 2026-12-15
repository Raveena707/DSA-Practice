package _02_Arrays;

import java.util.Arrays;

public class _03_PracticeTwoPointer {

//     static void moveZeros(int[] arr) {
//         int insertPos = 0;

//         // Move all non-zero elements to the front
//         for (int i = 0; i < arr.length; i++) {
//             if (arr[i] != 0) {
//                 arr[insertPos++] = arr[i];
//             }
//         }

//         // Fill remaining positions with 0
//         while (insertPos < arr.length) {
//             arr[insertPos++] = 0;
//         }
//     }

 static void moveZeroes(int[] arr) {

        int index = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                int temp = arr[i];
                arr[i] = arr[index];
                arr[index] = temp;

                index++;
            }
        }
}




    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};

        moveZeroes(arr);

        System.out.println(Arrays.toString(arr));
    }
}
