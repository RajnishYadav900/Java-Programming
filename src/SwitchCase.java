import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a character");
        char ch = sc.next().charAt(0);
    switch (ch){
        case 'a':
            System.out.println("vowel");
        case 'e':
            System.out.println("vowel");
        case 'i':
            System.out.println("vowel");
        case 'o':
            System.out.println("vowel");
        case 'u':
            System.out.println("vowel");
        default:
            System.out.println("constant");
    }
    }
}
