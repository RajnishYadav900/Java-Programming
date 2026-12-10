package clsandobj;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch;
        System.out.println("enter your account name:");
        String name = sc.nextLine();
        System.out.println("enter your account number");
        String num = sc.next();
        sc.nextLine();
        System.out.println("enter your  initial balance:");
        double balan = sc.nextDouble();
        Account a = new Account(name, num, balan);
        System.out.println("****************************");
        System.out.println("welcome to NIC Asia bank ");
        System.out.println("***************************");
        do {
            System.out.println("1.Deposit\n2.withdraw\n3.balance enquiry");
            System.out.println("enter your choice:(1-3)");
            int choice = sc.nextInt();
            double amt;
            switch (choice) {
                case 1:
                    System.out.println("hey user give me account for deposite:");
                    amt = sc.nextDouble();
                    System.out.println(a.deposite(amt));
                    break;
                case 2:
                    System.out.println("hey user give me account for withdraw:");
                    amt = sc.nextDouble();
                    System.out.println(a.withdraw(amt));
                    break;
                case 3:
                    System.out.println(a.balanceEnquiry());
                    break;
                default:
                    System.out.println("Invalid operation");
            }
                    System.out.println("Do you want to continue....(y/n)");
                    ch = sc.next().charAt(0);
            }
        while(ch=='y');
            System.out.println("Thank for using our service..");
            System.out.println("visit again !!!");
        }
    }

