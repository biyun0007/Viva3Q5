/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package viva3q5;

/**
 *
 * @author Biyun
 */
public class BankAccount {
    String accountNumber;
    String accountHolderName;
    private double balance;
    
    public BankAccount(String accNum,String name,double blc){
        accountNumber=accNum;
        accountHolderName=name;
        balance=blc;
    }
    public BankAccount(String accNum,String name){
        accountNumber=accNum;
        accountHolderName=name;
        balance=0;
    }
    
    void deposit(double amount){
        balance +=amount;
        System.out.println("Depositing $"+amount+" into acc "+getAccountNumber()+"...");
        System.out.println("New balance: $"+getBalance());
    }
    
    boolean withdraw(double amount){
        if(balance>=amount){
            balance -=amount;
            return true;
        }
        else{
            return false;
        }
    }
    
    String getAccountNumber(){
        return accountNumber;
    }
    
    String getAccountHolderName(){
        return accountHolderName;
    }
    
    double getBalance(){
        return balance;
    }
}
