package clsandobj;

public class Account {
    String accName;
    String accNum;
    double balance;
    static String bankName = "NIC";
    //constructor
    Account(String accName,String accNum,double balance){
        this.accName=accName;
        this.accNum=accNum;
        this.balance=balance;
    }
    //withdraw
    public String withdraw(double amount){
        if(amount>balance){
            return"sorry invalid balance";
        }
        else{
            balance=balance-amount;
            System.out.println("withdraw successful!!");
            return"New balance is:"+this.balance;
        }
    }
    //Deposit method
    public String deposite(double amount){
        balance=balance+amount;
        System.out.println("deposite sucessfull!!!");
        return "New Balance:"+this.balance;
    }
    //balance enquiry
    public String balanceEnquiry(){

        return"your current balance:"+this.balance;
    }
}

