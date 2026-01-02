/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package viva3q5;

import java.util.ArrayList;

/**
 *
 * @author Biyun
 */
public class Customer {
    String name;
    String customerID;
    ArrayList<BankAccount> accounts;

    public Customer(String name,String id) {
        this.name=name;
        customerID=id;
        accounts = new ArrayList<>();
    }
    
    void addAccount(BankAccount account){
        accounts.add(account);
    }
    
    BankAccount getAccount(String accountNumber){
       for(BankAccount acc: accounts){
           if(acc.getAccountNumber().equals(accountNumber))
               return acc;
       }return null;
    }
    
    String getName(){
        return name;
    }
    
    String getCustomerId(){
        return customerID;
    }
    
    void displayAllAccounts(){
        if(accounts.isEmpty()){
            System.out.println("No account found.");
        }else{
            System.out.println("Displaying all accounts for customer "+name+" :");
            for(BankAccount acc:accounts){
                System.out.println("AccountNumber: "+acc.getAccountNumber()+", Balance: $"+acc.getBalance());
            }
        }
    }
}
