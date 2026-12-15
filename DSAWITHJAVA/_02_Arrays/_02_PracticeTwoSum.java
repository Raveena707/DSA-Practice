package _02_Arrays;
import java.util.Arrays;
import java.util.Scanner;
public class _02_PracticeTwoSum{

        static void init(int[] arr){
                for(int i=0;i<arr.length;i++){
                        arr[i]=(int)(Math.random()*10+1);
                }
        }

        static int[] twoSum(int[] arr,int target){
                int indices[] = { -1, -1 };
                for (int i = 0; i < arr.length; i++) {
                        for (int j = i + 1; j < arr.length; j++) {
                                System.out.println(
                                        "comparing " + i + " and " + j + " :" + arr[i] + "+" + arr[j] + "=" + (arr[i] + arr[j]));
                                int sum = arr[i] + arr[j];
                if (sum == target) {
                    indices[0] = i;
                    indices[1] = j;
                    return indices;
                }
            }
        }
        return indices;
    }


        public static void main(String[] args) {

                // 1. Given an array of integers and a target value, return the indices of the
                //  two numbers whose sum equals the target. Two Sum: Given [2,7,11,15], target=9. Return indices.

                // int[] arr=new int[10];
                int[] arr={2,7,11,15};
                 System.out.println(Arrays.toString(arr));
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter target:");
        int target = sc.nextInt();
        int[] indices = twoSum(arr, target);
       if (indices[0] == -1) {
            System.out.println("No pair found.");
        } else {
            System.out.println(
                    "arr[" + indices[0] + "] + arr[" + indices[1] + "] = " + target);
        }
        sc.close();



                
        }
}