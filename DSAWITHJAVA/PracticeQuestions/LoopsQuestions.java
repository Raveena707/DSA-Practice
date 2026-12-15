package PracticeQuestions;

public class LoopsQuestions {

// 1. Write a program in java to display the first 100 natural numbers.  
// Expected Output :
// 1 2 3 4 5 6 7 8 9 10 . . .

static void displayNaturalNumbers(){
        for(int i=1;i<=100; i++){
                System.out.println(i);
        }
}

// 2. Write a java program to find the sum of first 10 natural numbers.  
// Expected Output :
// The first 10 natural number is :
// 1 2 3 4 5 6 7 8 9 10
// The Sum is : 55
static void sumOfNaturalNumbers(){
        int sum=0;
        System.out.println("The firt 10 natural numbers are:");
        for(int i=1;i<=10;i++){
                System.out.println(i+" ");
                sum+=i;
        }
        System.out.println("The Sum is : " + sum);
}

// 3. Write a program in java to display n terms of natural number and their sum. 
// Test Data : 7
// Expected Output :
// The first 7 natural number is :
// 1 2 3 4 5 6 7
// The Sum of Natural Number upto 7 terms : 28

static void displayNaturalNumbersAndTheirSum(int n){
        int sum=0;
        System.out.println("The first "+ n+"natural numbers are:");
        for(int i=1;i<=n;i++){
                System.out.println(i+"");
                sum+=i;
        }
        System.out.println("The sum of natural numbers upto "+n+" terms: "+sum);
}

// 4. Write a program in java to read 10 numbers from keyboard and find their sum and average.  
// Test Data :
// Input the 10 numbers :
// Number-1 :2
// ...
// Number-10 :2
// Expected Output :
// The sum of 10 no is : 55
// The Average is : 5.500000

 static void sumAndAverageOfTenNumbers(){
        int sum=0;
        double average;
        System.out.println("Input the 10 numbers:");
        for(int i=1;i<=10;i++){
                // Assuming numbers are read from keyboard
                sum+=i;
        }
        average=(double)sum/10;
        System.out.println("The sum of 10 no is : " + sum);
        System.out.println("The Average is : " + average);
}

// 5. Write a program in java to display the cube of the number upto given an integer.  
// Test Data :
// Input number of terms : 5
// Expected Output :
// Number is : 1 and cube of the 1 is :1
// Number is : 2 and cube of the 2 is :8
// Number is : 3 and cube of the 3 is :27
// Number is : 4 and cube of the 4 is :64
// Number is : 5 and cube of the 5 is :125

static void displaycubeOfNumber(int n){
        for(int i=1;i<=n;i++){
                int cube=i*i*i;
                System.out.println("The number is: " +i+ " and cube of the " +i +" is: "+cube);
        }
}

// 6. Write a program in java to display the multiplication table of a given integer.  
// Test Data :
// Input the number (Table to be calculated) : 15
// Expected Output :
// 15 X 1 = 15
// ...
// ...
// 15 X 10 = 150

static void displayMultiplicationTable(int n){
        for(int i=1;i<=10;i++){
                System.out.println(n+" X "+i+" = "+(n*i));
        }
}

// 7. Write a program in java to display the multipliaction table vertically from 1 to 8.  
// Test Data :
// Input upto the table number starting from 1 : 8
// Expected Output :
// Multiplication table from 1 to 8
// 1x1 = 1, 2x1 = 2, 3x1 = 3, 4x1 = 4, 5x1 = 5, 6x1 = 6, 7x1 = 7, 8x1 = 8
// ...
// 1x10 = 10, 2x10 = 20, 3x10 = 30, 4x10 = 40, 5x10 = 50, 6x10 = 60, 7x10 = 70, 8x10 = 80

static void displayVerticalMultiplicationTable(int n){
        for(int i=1;i<=10;i++){
                System.out.print("");
                for(int j=1;j<=n;j++){
                        System.out.print(j+"x"+i+" = "+(j*i)+", ");
                }
                System.out.println();
        }
}

// 8. Write a program in java to display the n terms of odd natural number and their sum .  
// Test Data
// Input number of terms : 10
// Expected Output :
// The odd numbers are :1 3 5 7 9 11 13 15 17 19
// The Sum of odd Natural Number upto 10 terms : 100

static void displayOddNaturalNumbersAndTheirSum(int n){
        int sum=0;
        System.out.println("The odd numbers are:");
        for(int i=1;i<=n;i++){
                int oddNumber=2*i-1;
                System.out.print(oddNumber+" ");
                sum+=oddNumber;
        }
        System.out.println("\nThe Sum of odd Natural Number upto "+n+" terms: "+sum);
}

// 9. take a number from user and find factorial of that
//    let num=5  -> 5*4*3*2*1 = 120

static void findFactorial(int num){
        int factorial=1;
        for(int i=num;i>=1;i--){
                factorial*=i;
                
        }
        System.out.println("The factorial of "+num+" is: "+factorial);
}

// 10. print fibonnaci series let n=10
//     0 1 1 2 3 5 8 13 21 34 
static void printFibonacciSeries(int n){
        int a=0,b=1;
        System.out.println("Fibonacci series upto "+n+" terms:");
        for(int i=1;i<=n;i++){
                System.out.println(a+" ");
                int c=a+b;
                a=b;
                b=c;
        }
}

// 11. check whether a no. is 3 digit armstrong or not i.e
//     153 = 1*1*1 + 5*5*5 + 3*3*3 => 153

// static void checkArmstongnumber(int num){
//         int originalNum=num;
//         int result=0;
//         while()

// }



public static void main(String[] args){
        // displayNaturalNumbers();
        // sumOfNaturalNumbers();
        // displayNaturalNumbersAndTheirSum(7);
        // sumAndAverageOfTenNumbers();
        // displaycubeOfNumber(5);
        // displayMultiplicationTable(15);
        // displayVerticalMultiplicationTable(8);
        // displayOddNaturalNumbersAndTheirSum(7);
        // findFactorial(5);
        // printFibonacciSeries(10);
}
}
        

