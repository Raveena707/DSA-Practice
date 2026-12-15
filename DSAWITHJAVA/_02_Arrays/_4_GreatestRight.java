 package _02_Arrays;

import java.util.Arrays;
import java.util.Stack;

public class _4_GreatestRight{

         static void init(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int) (Math.random() * 10 + 1);
        }
    }

    static void greatestRight(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int greatest = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > greatest) {
                    greatest = arr[j];
                    break;
                }
            }
            if (greatest > arr[i])
                arr[i] = greatest;
            else
                arr[i] = -1;
        }
    }

    static int[] nextGreater(int[] arr) {

        int[] result = new int[arr.length];
        Stack<Integer> stack = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {

            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }

            result[i] = stack.isEmpty() ? -1 : stack.peek();

            stack.push(arr[i]);
        }

        return result;
    }

        public static void main(String [] args){
                 // 3. For every element in an array, find the first greater element on its right
        // side.
        // If no greater element exists, return -1.
        // Input ->[13,7,6,12]
        // Output -> [-1,12,12,-1]

        // int[] arr = { 13, 7, 6, 12 };
        int[] arr = { 2, 9, 5, 6, 4, 8 }; // -> [9, -1, 6, 8, 8, -1]
        System.out.println(Arrays.toString(arr));
        // greatestRight(arr);



}

 }