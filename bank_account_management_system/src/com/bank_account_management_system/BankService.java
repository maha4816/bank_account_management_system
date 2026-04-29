package com.bank_account_management_system;

import java.util.*;

public class BankService {

    List<Customer> customers = new ArrayList<>();
    List<Account> accounts = new ArrayList<>();
    Map<Integer, Customer> customerMap = new HashMap<>();

    
    public void addData() {
        customers.add(new Customer(1, "John", "Hyderabad"));
        customers.add(new Customer(2, "Alice", "Chennai"));
        customers.add(new Customer(3, "Bob", "Hyderabad"));

        accounts.add(new Account(101, 1, 5000, "Savings"));
        accounts.add(new Account(102, 2, 8000, "Current"));
        accounts.add(new Account(103, 3, 3000, "Savings"));

        
        for (Customer c : customers) {
            customerMap.put(c.id, c);
        }
    }

    
    public void deposit(int accId, double amount) {
        for (Account acc : accounts) {
            if (acc.id == accId) {
                acc.balance += amount;
            }
        }
    }

  
    public void withdraw(int accId, double amount) {
        for (Account acc : accounts) {
            if (acc.id == accId && acc.balance >= amount) {
                acc.balance -= amount;
            }
        }
    }

    
    public void removeLowBalance() {
        accounts.removeIf(acc -> acc.balance < 2000);
    }

    
    public void displayCustomersByCity(String city) {
        System.out.println("Customers from " + city + ":");
        for (Customer c : customers) {
            if (c.city.equals(city)) {
                System.out.println(c.name);
            }
        }
    }

   
    public void displayAccountsByBalance(double amount) {
        System.out.println("\nAccounts with balance > " + amount + ":");
        for (Account acc : accounts) {
            if (acc.balance > amount) {
                System.out.println(acc.id + " -> " + acc.balance);
            }
        }
    }

    
    public void sortAccounts() {
        accounts.sort((a, b) -> Double.compare(b.balance, a.balance));

        System.out.println("\nSorted Accounts:");
        for (Account acc : accounts) {
            System.out.println(acc.id + " -> " + acc.balance);
        }
    }

    
    public void displayAccountCustomerMapping() {
        System.out.println("\nAccount-Customer Mapping:");
        for (Account acc : accounts) {
            Customer c = customerMap.get(acc.customerId);
            System.out.println(acc.id + " -> " + c.name + " -> " + acc.balance);
        }
    }
}
