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
public class Bank {
    String bankName;
    ArrayList<Customer> customers;
    
    public Bank(String name){
        bankName=name;
        customers=new ArrayList<>();
    }
    
    void addCustomer(Customer customer){
        customers.add(customer);
    }
    
    Customer getCustomer(String customerId){
        for(Customer cus:customers){
            if(cus.getCustomerId().equals(customerId)){
                return cus;
            }
        }return null;
    }
    
    void displayAllCustomers(){
        System.out.println("Displaying all customers of "+bankName+":");
        for(Customer cus:customers){
            System.out.println("Customer: "+cus.getName() +" ,ID: "+cus.getCustomerId());
        }
    }
}
