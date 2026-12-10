import java.util.Scanner;

public class Hello_World {
    public static void main(String[] args) {
        System.out.println("Hello World!!");
        System.out.println("welcome to the additional program!!");
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the first number:");
        int first = sc.nextInt();
        System.out.print("enter the second number:");
        int second = sc.nextInt();
        System.out.print("enter the third number:");
        int third=sc.nextInt();
        int result = first + second + third;
        System.out.println("the result is:" + result);
        System.out.println("welcome to c program.....");
        for (int i = 0; i <= 5; i++) {
            System.out.println(i);
        }
    }
}
