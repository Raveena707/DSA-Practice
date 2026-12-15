package _01_Recursion;
class Factorial{
static int fact(int num){
        if(num==0 || num==1){
                return 1;
        }
        else{
                return num* fact(num-1);
        }

}

static void callTree(int num){

        if(num>0){
                System.out.println(num +"");
                callTree(num-1);
                // Thread.sleep(5000);
                callTree(num-1);
        }
}




public static void main (String args[]){
        System.out.println("Main Started");
        // int result=fact(4);
        // System.out.println("Factorial :" + result);
        callTree(3);
        System.out.println("Main Ended");
}

}