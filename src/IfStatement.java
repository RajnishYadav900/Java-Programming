import java.util.Scanner;

public class IfStatement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int number;
        System.out.println("enter the number");
        number=sc.nextInt();
        if(number<0){
            System.out.println("the number is negtive");
        }
        System.out.println("statement outside if block");
    }
}
