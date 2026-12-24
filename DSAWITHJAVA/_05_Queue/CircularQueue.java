package _05_Queue;

import java.util.Arrays;

class Queue{
        String arr[];
        int front,rear;
        Queue(int size){
                arr=new String[size];
                front=rear=-1;
        }
        void offer (String data){
                if(isFull()){
                        System.out.println("Queue is full");
                        return;

                }
                if(front==-1 ){
                        front=0;
                }
                
                arr[++rear]=data;
                System.out.println(data + " added"+Arrays.toString(arr));
              


        }

        String poll(){

                if(isEmpty()){
                        System.out.println("Queue is empty");
                        return " ";
                }
                String data=arr[front];
                arr[front++]=null;
                System.out.println(data +" deleted from"+ Arrays.toString(arr));
                return data;

        }

        boolean isEmpty(){
                if(front==rear+1 ||front==-1){
                        return true;

                }
                return false;

        }
        boolean isFull(){
                if(rear==arr.length-1){
                        return true;
                }
                return false;

        }

        String peek(){
                if(isEmpty()){
                        System.out.println("Queue is empty");
                        return "";
                }
                return arr[front];

        }
}

public class CircularQueue {

        public static void main(String[]args) throws InterruptedException{
                // Queue is FIFO
                Queue Line=new Queue(5);
                Line.poll();
                Line.offer("Raveena");
                Line.offer("Raveena");

                Line.offer("Swastik");

                Line.offer("Raveena");

                Line.offer("Tejal");
                System.out.println("Line is:");

                while(!Line.isEmpty()){
                        String data=Line.poll();
                        System.out.println(data); 

                }

        }
        
}
