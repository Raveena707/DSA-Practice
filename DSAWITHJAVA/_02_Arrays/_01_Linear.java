package _02_Arrays;
import java.util.Arrays;
import java.util.Scanner;

public class _01_Linear{
        static void init(int[] arr){
                for(int i=0;i< arr.length;i++){
                        arr[i]=(int)(Math.random()*100 +1);
                }
        }
        static int linearSearch(int[] arr,int key){
                for(int i=0; i<arr.length;i++){
                        if(arr[i]==key){
                                return i;
                        }
                        
                }
                return -1;
        }

        static void bubbleSort(int[] arr){
                for(int i=0;i<arr.length-1;i++){
                        for(int j=0;j<arr.length-i-1;j++){
                                if(arr[j]>arr[j+1]){
                                        int temp=arr[j];
                                        arr[j]=arr[j+1];
                                        arr[j+1]=temp;
                                }
                        }
                }

                
        }

        private static int binarySearch(int[] arr,int key){
                int low=0;
                int high=arr.length-1;
                int mid;
                while(low<=high) {
            System.out.println(low+" "+high);
            mid=(low+high)/2;
            if (arr[mid]==key) 
            {
                return mid;
            }
            else if(key>arr[mid])
            {
                low=mid+1;
            }
             else if(key<arr[mid])
            {
                high=mid-1;
            }
        }
        return -1;
                        

                }
        

        public static void main(String[]args){
                int[] arr= new int[100];
                init(arr);
                System.out.println(Arrays.toString(arr));


                bubbleSort(arr);
                 System.out.println(Arrays.toString(arr));

         Scanner sc=new Scanner(System.in);
                System.out.println("Enter the key to be searched");
                int key=sc.nextInt();
                // int index=linearSearch(arr, key);
                int index=binarySearch(arr,key);
                if(index<0){
                        System.out.println(key+"not found in array");
                }
                else{
                        System.out.println("Found"+key+"at index"+index);
                }
                sc.close();
        // }
        
}
}