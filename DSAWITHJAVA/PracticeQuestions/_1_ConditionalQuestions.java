package PracticeQuestions;


import java.util.Scanner;

public class _1_ConditionalQuestions {

//  1. Write a java program to accept two integers and check whether they are equal or not. 
// Test Data : 15 15
// Expected Output :
// Number1 and Number2 are equal

static void checkNumber1(){
 Scanner sc= new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        if(num1==num2){
                System.out.println("Number1 and number2 are equal");
        }
        else{
                System.out.println("Number1 and number2 are not equal");
}
}


// 2. Write a java program to check whether a given number is even or odd. 
// Test Data : 15
// Expected Output :
// 15 is an odd integer

//  Write a java program to check whether a given number is positive , negative or zero. 
// Test Data : 15
// Expected Output :
// 15 is a positive number4.
// 

// Write a java program to find whether a given year is a leap year or not. 
// Hint:Every year that is exactly divisible by four is a leap year, except for years that are exactly divisible by 100, but these centurial years are leap years if they are exactly divisible by 400. For example, the years 1700, 1800, and 1900 are not leap years, but the years 1600 and 2000 are. 
// https://en.wikipedia.org/wiki/Leap_year
// Test Data : 2016
// Expected Output :
// 2016 is a leap year.



static void checkNumber(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number: ");
        int num= sc.nextInt();
        if(num>0){
                System.out.println(num +"is a positive number");
        }
        else if(num==0){
                System.out.println(num +"is a zero number"); 
        }
        else{
                System.out.println(num+"is a negative number");
        }
}

static void checkLeapYear(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your year: ");
        int year= sc.nextInt();
        if (year % 400 == 0) {
                  System.out.println("Leap Year");
}               else if (year % 100 == 0) {
                              System.out.println("Not a Leap Year");
}                        else if (year % 4 == 0) {
                              System.out.println("Leap Year");
}                      else {
                                 System.out.println("Not a Leap Year");
}
}

//  Write a java program to read the age of a candidate and determine whether it is eligible for casting his/her own vote. 
// Test Data : 21
// Expected Output :
// Congratulation! You are eligible for casting your vote.

static void checkVotingEligibility(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age=sc.nextInt();
        if(age>=18){
                System.out.println("Congratulation! you are eligible for casting your vote.");

        }
        else{
                System.out.println("Sorry! you are not eligible to cast your vote. you need to wait for "+(18-age)+" years");
        }
}


// Write a java program to read the value of an integer m and display the value of n is 1 when m is larger than 0, print n=0 when m is 0 and -1 when m is less than 0. 
// Test Data : -5
// Expected Output :
// The value of n = -1

static void checkValueOfN(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number: ");
        int m=sc.nextInt();
        
        if(m>0){
        System.out.println("The value of n=1");
        }
        else if(m==0){
                System.out.println("The value of n=0");
        }
        else {
                System.out.println("The value of n=-1");
        }
}

// 7. Write a java program to accept the height of a person in centimeter and categorize the person according to their height. 
// let Dwarf: Less than 150 cm
// Medium: 150 cm to 180 cm
// Tall: Greater than 180 cm
// Test Data : 135
// Expected Output :
// The person is Dwarf.


static void checkHeight(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your height in cm: ");
        int height=sc.nextInt();
        if(height<150){
                System.out.println("The person is Dwarf:");

        }
        else if(height>=150 && height<=180){
                System.out.println("The person is Medium:");
        }
        else{
                System.out.println("The prson is Tall:");
        }
        }

// 8. Write a java program to find the largest of three numbers. 
// Test Data : 12 25 52
// Expected Output :
// 1st Number = 12,        2nd Number = 25,        3rd Number = 52
// The 3rd Number is the greatest among three

 static void checkLargestOfThreeNumbers(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter three numbers: ");
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        int num3=sc.nextInt();
        if(num1>num2 && num1>num3){
                System.out.println("The 1st Number is the greatest among three");
        }
        else if(num2>num1 && num2>num3){
                System.out.println("The 2nd Number is the greatest among three");
        }
        else{
                System.out.println("The 3rd Number is the greatest among three");
        }
 }

//  9. Write a java program to accept a coordinate point in a XY coordinate system and determine in which quadrant the coordinate point lies. 
// Test Data : 7 9
// Expected Output :
// The coordinate point (7,9) lies in the First quadrant.

static void checkCoordinatePoint(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the coordinate point: ");
        int x=sc.nextInt();
        int y=sc.nextInt();
        if(x>0 && y>0){
                System.out.println("The coordinate point ("+x+","+y+") Lies in the first quadrant");
        }
        else if(x<0 && y>0){
                System.out.println("The coordinate point ("+x+","+y+") Lies in the second quadrant");
        }
        else if(x<0 && y<0){
                System.out.println("The coordinate point ("+x+","+y+") Lies in the third quadrant");
        }
        else{
                System.out.println("The coordinate point ("+x+","+y+") Lies in the fourth quadrant");
        }
        }

//  10. Write a java program to find the eligibility of admission for a professional course based on the following criteria: 
// Eligibility Criteria : Marks in Maths >=65 and Marks in Phy >=55 and Marks in Chem>=50 and Total in all three subject >=170 or Total in Maths and Physics >=140 
// -----------------------------------------------------------------------------
// Input the marks obtained in Physics :65 Input the marks obtained in Chemistry :51 Input the marks obtained in Mathematics :72 Total marks of Maths, Physics and Chemistry : 188 Total marks of Maths and Physics : 137 The candidate is not eligible.
// Expected Output :
// The candidate is not eligible for admission.

 static void checkElgibilityForAdmission(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the marks obtained in physics:");
        int phy=sc.nextInt();
        System.out.println("Enter the marks obtained in chemistry:");
        int chem=sc.nextInt();
        System.out.println("Enter the marks obtained in mathematics:");
        int math=sc.nextInt();
        int total=phy+chem+math;
        int totalMathPhy=phy+math;
        if(phy>=55 && chem>=50 && math>=65 && total>=170 || totalMathPhy>=140){
                System.out.println("The candidate is eligible for admission ");
        }
        else{
                System.out.println("The candidate is not eligible for admission ");
        }
 }

//  11. Write a java program to calculate the root of a Quadratic Equation and find out that it is real,imaginary or complex. 
// Quadratic Equation is of the form ax^2 + bx + c = 0
// D=b^2-4ac
// If D>0 then roots are real and distinct
// If D=0 then roots are real and equal
// If D<0 then roots are imaginary
// to get the root of D use Math.sqrt(D)
// Test Data : 1 5 7
// Expected Output :
// Root are imaginary;
// No solution.

static void checkRootOfQuadraticEquation(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of a:");
        int a=sc.nextInt();
        System.out.println("Enter the value of b:");
        int b=sc.nextInt();
        System.out.println("Enter the value of c:");
        int c=sc.nextInt();
        int D=b*b-4*a*c;
        if(D>0){
                System.out.println("Roots are real and distinct");
        }
        else if(D==0){
                System.out.println("Roots are real and equal");
        }
        else{
                System.out.println("Roots are imaginary");

        }
        }

//  12. Write a java program to read roll no and marks of three subjects and calculate the total, percentage and division. 
// Test Data :
// Input the Roll Number of the student :784
// Input the marks of Physics, Chemistry and Computer Application : 70 80 90
// Expected Output :
// Roll No : 784
// Marks in Physics : 70
// Marks in Chemistry : 80
// Marks in Computer Application : 90
// Total Marks = 240
// Percentage = 80.00
// Division = First

static void checkStudentDivision(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the roll number of student:");
        int rollNo=sc.nextInt();
        System.out.println("Enter the marks of physics,chemistry and computer application:");
        int phy=sc.nextInt();
        int chem=sc.nextInt();
        int comp=sc.nextInt();
        int total=phy+chem+comp;
        double percentage=(total/300.0)*100;
        System.out.println("Roll No.:"+rollNo);
        System.out.println("Marks in physics:"+phy);
        System.out.println("Marks in chemistry:"+chem);
        System.out.println("Marks in computer application:"+comp);
        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + String.format("%.2f", percentage));
        if(percentage>=60){
                System.out.println("Division=First");
        }
        else if(percentage>=50 && percentage<60){
                System.out.println("Division=Second");
        }
        else if(percentage>=40 && percentage<50){
                System.out.println("Division=Third");
        }
        else{
                System.out.println("Division=Fail");
        }
}

// 13. Write a java program to read temperature in centigrade and display a suitable message according to temperature state below : 
// Temp < 0 then Freezing weather
// Temp 0-10 then Very Cold weather
// Temp 10-20 then Cold weather
// Temp 20-30 then Normal in Temp
// Temp 30-40 then Its Hot
// Temp >=40 then Its Very Hot
// Test Data :
// 42
// Expected Output :
// Its very hot.

static void checkTemperature(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the temperature in centigrade:");
        int temp=sc.nextInt();
        if(temp<0){
                System.out.println("Freezing weather");
        }
        else if(temp>=0 && temp<10){
                System.out.println("Very Cold weather");
        }
        else if(temp>=10 && temp<20){
                System.out.println("Cold weather");
        }
        else if(temp>=20 && temp<30){
                System.out.println("Normal in Temp");
        }
        else if(temp>=30 && temp<40){
                System.out.println("Its Hot");
        }
        else{
                System.out.println("Its Very Hot");
        }
}

// 14. Write a java program to check whether a triangle is Equilateral, Isosceles or Scalene. 
// Test Data :
// 50 50 60
// Expected Output :
// This is an isosceles triangle.
static void checkTriangleType(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the three sides of triangle:");
        int side1=sc.nextInt();
        int side2=sc.nextInt();
        int side3=sc.nextInt();
        if(side1==side2 && side2==side3){
                System.out.println("This is an Equilateral triangle");
        }
        else if(side1==side2 || side2==side3 ||side1==side3){
                System.out.println("This is an Isosceles triangle");
        }
        else{
                System.out.println("This is a Scalene triangle");
        }
        }

//  15. Write a java program to check whether a triangle can be formed by the given value for the angles. 
// Test Data :
// 40 55 65
// Expected Output :
// The triangle is not valid.

  static void checkTriangleValidity(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first side: ");
        int a = sc.nextInt();

        System.out.print("Enter second side: ");
        int b = sc.nextInt();

        System.out.print("Enter third side: ");
        int c = sc.nextInt();

        if ((a + b > c) &&
            (a + c > b) &&
            (b + c > a)){
                System.out.println("The triangle is valid.");
        }
        else{
                System.out.println("The triangle is not valid.");
        }
  }

//  16. Write a java program to check whether a character is an alphabet, digit or special character. 
// Test Data :
// @
// Expected Output :
// This is a special character.

static void checkCharacterType(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a character:");
        char ch=sc.next().charAt(0);
        if((ch>='a'&& ch<='z') || (ch>='A'&& ch<='Z')){
                System.out.println("This is an alphabet");
        }
        else if(ch>='0' && ch<='9'){
                System.out.println("This is a digit");
        }
        else{
                System.out.println("This is a special character");
        }
}


// 17. Write a java program to check whether an alphabet is a vowel or consonant. 
// Test Data :
// k
// Expected Output :
// The alphabet is a consonant.


static void checkAlphabetType(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter an alphabet:");
        char ch=sc.next().charAt(0);
        if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u'|| ch=='A'|| ch=='E'|| ch=='I'|| ch=='O'|| ch=='U'){
                System.out.println("The alphabet is a vowel.");
        }
        else{
                System.out.println("The alphabet is a consonant.");
        }
}

// 18. Write a java program to calculate profit and loss on a transaction. 
// Test Data :
// 500 700
// Expected Output :
// You can booked your profit amount : 200

static void checkProfitAndLoss(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the cost price:");
        int costPrice=sc.nextInt();
        System.out.println("Enter the selling price:");
        int sellingPrice=sc.nextInt();
        if(sellingPrice>costPrice){
                System.out.println("You can booked your profit amount : " + (sellingPrice-costPrice));
        }
        else{
                System.out.println("You have a loss of amount : " + (costPrice-sellingPrice));
        }
}


// 19. Write a program in java to calculate and print the Electricity bill of a given customer. 
// The customer id, customer name and unit consumed by the user should be taken from the keyboard
// and display the total amount to pay to the customer. The charge are as follow : 

// Unit	                                Charge/unit
// upto 199	                            @3.20
// 200 and above but less than 400	        @5.50
// 400 and above but less than 600	        @8.80
// 600 and above	                        @9.00
// If bill exceeds Rs.1000 then a surcharge of 15% will be charged and the minimum bill should be of Rs. 200/-

// Test Data :
// 1001
// 800
// Expected Output :
// Customer ID NO :1001
// unit Consumed :800
// Amount Charges @Rs. 9.00 per unit : 7200.00
// Surchage Amount : 1080.00
// Net Amount Paid By the Customer : 8280.00

static void checkElectricityBill(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the customer id:");
        int customerId=sc.nextInt();
        System.out.println("Enter the customer name:");
        String customerName=sc.next();
        System.out.println("Enter the unit consumed:");
        int unitsConsumed=sc.nextInt();
        double chargePerUnit=0;
        if(unitsConsumed<=199){
                chargePerUnit=3.20;
        }
        else  if(unitsConsumed<=400 && unitsConsumed>199){
                chargePerUnit=5.50;
        }
        else if(unitsConsumed<=600 && unitsConsumed>400){
                chargePerUnit=8.80;
        }
        else{
                chargePerUnit=9.00;
        }

        double amountCharges=unitsConsumed*chargePerUnit;
        double surchargeAmount=0;
        if(amountCharges>1000){
                surchargeAmount=amountCharges*0.15;
        } 
        System.out.println("Customer ID No.:"+customerId);
        System.out.println("Customer Name:" + customerName);
        System.out.println("Units Consumed:" + unitsConsumed);
        System.out.println("Amount Charges @Rs. " + chargePerUnit + " per unit :" + amountCharges);
        System.out.println("Surchage Amount :" + surchargeAmount);
        System.out.println("Net Amount Paid By the Customer :" + (amountCharges + surchargeAmount));
}

// 20. Write a program in java to accept a grade and declare the equivalent description : 

// Grade	Description
// E	Excellent
// V	Very Good
// G	Good
// A	Average
// F	Fail
// Test Data :
// Input the grade :A
// Expected Output :
// You have chosen : Average

static void checkGradeDescription(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the grade:");
        char grade=sc.next().charAt(0);
        switch(grade){
                case 'E':
                        System.out.println("You have chosen :E");
                        case'V':
                        System.out.println("You have chosen :V");
                        break;
                case 'G':
                        System.out.println("You have chosen :G");
                        break;
                case 'A':
                        System.out.println("You have chosen :A");
                        break;
                case 'F':
                        System.out.println("You have chosen :F");
                        break;
                default:
                        System.out.println("Invalid grade entered.");
        }
}

// 21. Write a program in java to read any day number in integer and display day name of week in word . 
// Test Data :
// 4
// Expected Output :
// Thursday

static void checkDayOfWeek(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the day number:");
        int dayNumber=sc.nextInt();
        switch(dayNumber){
                case 1:
                 System.out.println("Monday");
                 break;
                case 2:
                System.out.println("Tuesday");
                break;
                 case 3:
                System.out.println("Wednesday");
                break;
                case 4:
                System.out.println("Thrusday");
                break;
                case 5:
                System.out.println("Friday");
                break;
                case 6:
                System.out.println("Saturday");
                break;
                case 7:
                System.out.println("Sunday");
                break;
                default:
               System.out.println("Invalid day number entered.");
        }
}

// 22. Write a program in java to read any digit, display in the word(only till 10 digits). 
// Test Data :
// 4
// Expected Output :
// Four

    static void checkdigitInWord(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a digit:");
        int digit=sc.nextInt();
        switch(digit){
                case 0:
                        System.out.println("Zero");
                        break;
                        case 1:
                                System.out.println("One");
                                break;
                        case 2:
                                System.out.println("Two");
                                break;
                        case 3:
                                System.out.println("Three");
                                break;
                        case 4:
                                System.out.println("Four");
                                break;
                        case 5:
                                System.out.println("Five");
                                break;
                        case 6:
                                System.out.println("Six");
                                break;
                        case 7:
                                System.out.println("Seven");
                                break;
                        case 8:
                                System.out.println("Eight");
                                break;
                        case 9:
                                System.out.println("Nine");
                                break;
                        default:
                                System.out.println("Invalid digit entered.");
        }
    }

//  23. Write a program in java to read any Month Number in integer and display Month name in the word. 
// Test Data :
// 4
// Expected Output :
// April

static void checkMonthName(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a month number:");
        int monthNumber=sc.nextInt();
        switch(monthNumber){
                case 1:
                        System.out.println("January");
                        break;
                case 2:
                        System.out.println("February");
                        break;
                case 3:
                        System.out.println("March");
                        break;
                case 4:
                        System.out.println("April");
                        break;
                case 5:
                        System.out.println("May");
                        break;
                case 6:
                        System.out.println("June");
                        break;
                case 7:
                        System.out.println("July");
                        break;
                case 8:
                        System.out.println("August");
                        break;
                case 9:
                        System.out.println("September");
                        break;
                case 10:
                        System.out.println("October");
                        break;
                case 11:
                        System.out.println("November");
                        break;
                case 12:
                        System.out.println("December");
                        break;
                default:
                        System.out.println("Invalid month number entered.");
        }
        }

// 24. Write a program in java to read any Month Number in integer and display the number of days for this month. 
// Test Data :
// 7
// Expected Output :
// Month have 31 days

static void checkMonthDays(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a month number:");
        int monthNumber=sc.nextInt();
        switch(monthNumber){
                case 1:
                        System.out.println("January has 31 days.");
                        break;
                case 2:
                        System.out.println("February has 28 days (29 in a leap year).");
                        break;
                case 3:
                        System.out.println("March has 31 days.");
                        break;
                case 4:
                        System.out.println("April has 30 days.");
                        break;
                case 5:
                        System.out.println("May has 31 days.");
                        break;
                case 6:
                        System.out.println("June has 30 days.");
                        break;
                case 7:
                        System.out.println("July has 31 days.");
                        break;
                case 8:
                        System.out.println("August has 31 days.");
                        break;
                case 9:
                        System.out.println("September has 30 days.");
                        break;
                case 10:
                        System.out.println("October has 31 days.");
                        break;
                case 11:
                        System.out.println("November has 30 days.");
                        break;
                case 12:
                        System.out.println("December has 31 days.");
                        break;
                default:
                        System.out.println("Invalid month number entered.");
        }
        }



//  25. Write a program in java which is a Menu-Driven Program to compute the area of the various geometrical shape. 
// Test Data :
// *********** Menu ************
// 1. Area of Circle
// 2. Area of Square
// 3. Area of Rectangle
// 4. Area of Triangle
// 5. Exit

static void checkAreaOfGeometricalShape(){
        Scanner sc=new Scanner(System.in);
        System.out.println("*********** Menu ************");
        System.out.println("1. Area of Circle");
        System.out.println("2. Area of Square");
        System.out.println("3. Area of Rectangle");
        System.out.println("4. Area of Triangle");
        System.out.println("5. Exit");
        int choice=sc.nextInt();

        switch(choice){
                case 1:
                        System.out.println("Enter the radius of circle:");
                        double radius=sc.nextDouble();
                        double areaOfCircle=22/7*radius*radius;
                        System.out.println("Area of Circle: " + areaOfCircle);
                        break;

        case 2:
                        System.out.println("Enter the side of square:");
                        double side=sc.nextDouble();
                        double areaOfSquare=side*side;
                        System.out.println("Area of Square: " + areaOfSquare);
                        break;
        case 3:
                         System.out.println("Enter the length of rectangle:");
                        double length=sc.nextDouble();
                        System.out.println("Enter the width of rectangle:");
                        double width=sc.nextDouble();
                        double areaOfRectangle=length*width;
                        System.out.println("Area of Rectangle: " + areaOfRectangle);
                        break;
             case 4:
                        System.out.println("Enter the base of triangle:");
                        double base=sc.nextDouble();
                        System.out.println("Enter the height of triangle:");
                        double height=sc.nextDouble();
                        double areaOfTriangle=0.5*base*height;
                        System.out.println("Area of Triangle: " + areaOfTriangle);
                        break;
        case 5:
                        System.out.println("Exiting...");
                        break;

                        default:
                                System.out.println("Invalid choice.Please select a valid option:");
        }}

//  26. Write a program in java which is a Menu-Driven Program to perform a simple calculation. 
// *********** Menu ************
// 1. Addition
// 2. Subtraction
// 3. Multiplication
// 4. Division
// 5. Exit
// Test Data :
// Enter your choice : 1
// Enter the first number : 10
// Enter the second number : 2
// Expected Output :
// The Addition of 10 and 2 is: 12

static void checkSimpleCalculation(){
        System.out.println("*********** Menu ************");
        System.out.println("1. Addition:");
        System.out.println("2. Subtraction:");
        System.out.println("3. Multiplication:");
        System.out.println("4. Division:");
        System.out.println("5. Exit");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your choice:");
        int choice=sc.nextInt();
        switch(choice){
                case 1:
                        System.out.println("Enter the first number:");
                        int num1=sc.nextInt();
                        System.out.println("Enter the second number:");
                        int num2=sc.nextInt();
                        int addition=num1+num2;
                        System.out.println("The addition of " +num1+ " and "+num2+" is: "+addition);
                        break;
                        case 2:
                                System.out.println("Enter the first number:");
                                 int n1=sc.nextInt();
                                System.out.println("Enter the second number:");
                                  int n2=sc.nextInt();
                                   int subtraction=n1-n2;
                                 System.out.println("The subtraction of " +n1+ " and "+n2+" is: "+subtraction);
                              break;

                               case 3:
                                System.out.println("Enter the first number:");
                                 int n=sc.nextInt();
                                System.out.println("Enter the second number:");
                                  int m=sc.nextInt();
                                   int multiplication=n*m;
                                 System.out.println("The multiplication of " +n+ " and"+m+"is:"+multiplication);
                              break;
                               case 4:
                                System.out.println("Enter the first number:");
                                 int n3=sc.nextInt();
                                System.out.println("Enter the second number:");
                                  int n4=sc.nextInt();
                                   int division=n3/n4;
                                 System.out.println("The division of " +n3+ " and "+n4+"is:"+division);
                              break;
                              case 5:
                                System.out.println("Exiting...");
                                break;
                                default:
                                        System.out.println("Invalid choice.Please select a valid option:");
        }
}

                       

        


 







public static void main(String[] args){
        // Scanner sc= new Scanner(System.in);
        // System.out.println("Enter a number:");
        // int num=sc.nextInt();
        // if(num%2==0){
        //         System.out.println(num+" is an even integer");
        // }
        // else{
        //         System.out.println(num+" is an odd integer");
        // }

        // checkNumber();
        // checkLeapYear();

        // checkVotingEligibility();
        // checkValueOfN();
        // checkHeight();
        // checkLargestOfThreeNumbers();
        // checkCoordinatePoint();
        // checkElgibilityForAdmission();
        // checkNumber1();
        // checkRootOfQuadraticEquation();
        // checkStudentDivision();
        // checkTemperature();
        // checkTriangleType();
        // checkTriangleValidity();
        // checkCharacterType();
        // checkAlphabetType();
        // checkProfitAndLoss();
        // checkElectricityBill();
        // checkGradeDescription();
        // checkDayOfWeek();
        // checkdigitInWord();
        // checkMonthName();
        // checkMonthDays();
        // checkAreaOfGeometricalShape();
        checkSimpleCalculation();

}

}
