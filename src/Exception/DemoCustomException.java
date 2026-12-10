package Exception;

import java.util.Scanner;

public class DemoCustomException {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int num=sc.nextInt();
        if(num>0) {
            throw new Exception("number positive dinu hunnnn.");
        }
        if (num==0){
            throw new Exception("number 0 dinuu hunnn..");
        }

    }
}
