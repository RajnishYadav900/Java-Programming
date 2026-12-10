package Exception;

import java.util.Scanner;

public class Divide {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter first number");
            int a = sc.nextInt();
            System.out.println("enter second number");
            int b = sc.nextInt();
            int result = a / b;
            System.out.println("the result is:" + result);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("b cant ne zero");
        }
    }
}
