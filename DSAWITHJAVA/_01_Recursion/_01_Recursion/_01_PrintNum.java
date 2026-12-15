package _01_Recursion;

public class _01_PrintNum {

        static void print(int num){
                if(num<=4){
                        System.out.println(num);
                        print(num+1);
                }
                else{
                        return;
                }
        }
        static void printReverse(int num){
                if(num<=4){// base condition
                          printReverse(num+1); // Back tracking
                        System.out.println(num);
                      
                }
        }

        public static void main(String args[]){
                System.out.println("Started");
                // printReverse(1);
                print(1);
                System.out.println("Ended");

        }

        
}
