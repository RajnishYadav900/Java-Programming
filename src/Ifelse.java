import java.util.Scanner;

public class Ifelse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num;
        System.out.print("enter for check number:");
        num=sc.nextInt();
        if (num%2==0){
            System.out.println("number is even:" +num);
        }
        else{
            System.out.println("number is odd:"+num);
        }
    }
}
