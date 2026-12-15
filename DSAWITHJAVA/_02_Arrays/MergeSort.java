package _02_Arrays;

import java.util.Arrays;

public class MergeSort{
        // private static void init(int[] arr){
                // for(int i=0;i<arr.length;i++){
                //         arr[i]=(int)(Math.random()*10+1);
                // }
        
        private static void mergeSort(int[] arr){
                mergeSort(arr,0,arr.length-1);
        }
        private static void mergeSort(int[] arr,int low,int high) {
                if(low>=high){
                        return;
                }
                int mid=low+(high-low)/2;
                mergeSort(arr,low,mid); //left half
                mergeSort(arr,mid+1,high);//right half
                merge(arr,low,mid,high);//merge the two halves
        }
        private static void merge(int[] arr,int low,int mid,int high) { 
                // create arr1 <- [low...mid] and arr2 <-[mid+1...high]

                int m1=mid-low+1;//size of left half
                int m2=high-mid;//size of right half

                int[] arr1=new int[m1];
                int[] arr2=new int[m2];
                for(int i=0;i<m1;i++){
                        arr1[i]=arr[low+i]; //copying left half to arr1
                }
                for(int i=0;i<m2;i++){
                        arr2[i]=arr[mid+1+i]; //copying right half to arr2
                }
                //merge arr1 and arr2 into arr[low...high]
               
                int i,j,k; 
                i=0;
                j=0;
                k=low;

                // Until we reach either end of either arr1 or arr2,pick Larger among elements arr1 and arr2
                // and place them in the correct position at arr[low...high]
                while(i<m1 && j<m2){
                        if(arr1[i]<=arr2[j]){
                                arr[k]=arr1[i];
                                i++;
                        }else{
                                arr[k]=arr2[j];
                                j++;
                        }
                        k++;
                }
                // Copy any remaining elements of either arr1 or arr2
                while(i<m1){
                        arr[k]=arr1[i];
                        i++;
                        k++;
                }
                while(j<m2){
                        arr[k]=arr2[j];
                        j++;
                        k++;
                }
                




        

        }
        public static void main(String[] args){
                // int arr[]=new int[10];
                // init(arr);
                int arr[]={28,55,46,38,16,89,83,30};
                System.out.println("Before Sorting: " + Arrays.toString(arr));
                mergeSort(arr);
                System.out.println("After Sorting: " + Arrays.toString(arr));

        }
}


        

