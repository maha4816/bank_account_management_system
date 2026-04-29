package com.bank_account_management_system;

public class MainApp {

    public static void main(String[] args) {

        BankService service = new BankService();

      
        service.addData();

       
        service.deposit(101, 2000);
        service.withdraw(102, 1000);
        service.removeLowBalance();

        
        service.displayCustomersByCity("Hyderabad");
        service.displayAccountsByBalance(5000);
        service.sortAccounts();
        service.displayAccountCustomerMapping();
    }
}
