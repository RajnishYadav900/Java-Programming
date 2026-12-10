import java.util.Scanner;

public class Factorial_Number {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number for factorial");
        int n1=sc.nextInt();
        Long fact=Factorial(n1);
        System.out.println("factoral is:"+fact);
    }
    public static long Factorial(int num){
        if(num<2){
            return 1;
        }
        Long fact= 1L;
        int i=2;
        while (i<=num){
            fact=fact*i;
            i++;
        }
        return fact;
    }
}
