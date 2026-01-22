import java.util.Scanner;

public class BankAccount {
    private double balance;
    public void deposit(double amount){
        if(amount>0){
            balance=balance+amount;
        }
        else{
            System.out.println("Invalid amount");
        }
    }
    public void withDraw(double amount){
        if(amount>0 && amount<=balance){
            balance=balance-amount;
        }
        else{
            System.out.println("Invalid amount");
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        BankAccount obj=new BankAccount();
        Double amount= sc.nextDouble();


    }
}
