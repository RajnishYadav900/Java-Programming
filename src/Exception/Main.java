package Exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void InvalidAge(int age)throws ArithmeticException{
        if(age<18){
            throw new ArithmeticException("ineligble to vote");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("enter a number:");
            int a=sc.nextInt();
            //file open //database connect
            //read write //crud operation
            //.....exception aaeyana
            if(a<0){
                throw new ArithmeticException("number cannot be negative...");
            }
            InvalidAge(a);


        }
        catch (InputMismatchException e){
            System.out.println("I am in catch block");


        }
        finally {
            //clean up code...resource must be closed-file closed-database connection closed
            System.out.println("i am finally .....hurray");

            //closed
        }
        }
    }

