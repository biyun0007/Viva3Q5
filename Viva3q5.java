/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package viva3q5;

/**
 *
 * @author Biyun
 */
public class Viva3q5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String Bankname="SimpleBank";
        Bank b1=new Bank(Bankname);
        Customer c1=new Customer("John Doe","C001");
        BankAccount a1=new BankAccount("A1001","John Doe",500);
        
        System.out.println("Welcome to "+Bankname);
        
        System.out.println("Creating a new customer: "+c1.getName()+" (ID: "+c1.getCustomerId()+")");
        System.out.println("Adding a savings account for "+c1.getName()+" with account number "+a1.getAccountNumber()+" and an initial deposit of $"+a1.getBalance()+".");
        c1.addAccount(a1);
        b1.addCustomer(c1);
        
        a1.deposit(200);        
        double amount=100;
        if(a1.withdraw(amount)){
            System.out.println("Withdrawing $"+amount+" from acc "+a1.getAccountNumber()+"...");
            System.out.println("New balance: $"+a1.getBalance());
        }else
            System.out.println("Invalid amount");
        
        c1.displayAllAccounts();
//        b1.displayAllCustomers();
        System.out.println("");
        
        //sample2:
        Customer c2=new Customer("Sam","C002");
        BankAccount a2=new BankAccount("A1002","Sam",500);
        System.out.println("Creating a new customer: "+c2.getName()+" (ID: "+c2.getCustomerId()+")");
        System.out.println("Adding a savings account for "+c2.getName()+" with account number "+a2.getAccountNumber()+" and an initial deposit of $"+a2.getBalance()+".");
        c2.addAccount(a2);
        b1.addCustomer(c2);
        
        a2.deposit(120);        
        amount=600;
        if(a2.withdraw(amount)){
            System.out.println("Withdrawing $"+amount+" from acc "+a2.getAccountNumber()+"...");
            System.out.println("New balance: $"+a2.getBalance());
        }else
            System.out.println("Invalid amount");
        
        c2.displayAllAccounts();
        System.out.println("");
        b1.displayAllCustomers();
    }
    
}
