import java.util.Scanner;

public class Multiplication_Table {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number for multiplication table");
        int num=sc.nextInt();
        MultiplicationTable(num);
    }
    public static void MultiplicationTable(int num){
        int i=1;
        while (i<=10){
            System.out.println(+num+ "*" +i+ "="+(num*i));
            i++;
        }
    }
}
