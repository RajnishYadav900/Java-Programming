package Exception;

import java.util.Scanner;

public class Factorial {
    static int factorial(int num) throws ArithmeticException{
        int fact=1;
        if(num<0){
            throw new ArithmeticException("cannot be zero");
        }
        else{
            for(int i=2;i<=num;i++){
                fact=fact*i;
            }
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int result=0;
        System.out.println("enter num for factorial");
        int a=sc.nextInt();
        try {
            result=factorial(a);
        } catch (ArithmeticException e) {
            System.out.println("bhai kina negative number diyeko ..");
        }
        System.out.println("The result is "+result);
    }
}
