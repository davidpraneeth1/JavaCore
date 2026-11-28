
package com.bank;

import java.util.Collection;
import java.util.HashMap;

public class Bank {

    HashMap<String, BankAccount> accounts = new HashMap<String, BankAccount>();

    public void openBankAccount(BankAccount acnt) {
        if(accounts.containsKey(acnt.getAcntNumber())) {
            System.out.println("Account already Existed..");
            return;
        } else {
            accounts.put(acnt.getAcntNumber(), acnt);
            System.out.println("Account created successfully...");
            System.out.println("Your Account Number is: " + acnt.getAcntNumber() + "\n");
        }
    }

    public void withdraw(String acntNumber, double amount) {

        BankAccount account = accounts.get(acntNumber);

        if(account == null) {
            System.out.println("No account found!!..\n");
            return;
        }

        if(account.withdraw(amount) == false) {
            System.out.println("Insufficient funds!!!\n");
            return;
        }

        System.out.println("Withdraw successful...\n");
        System.out.println("Account Balance:" + account.getBalance() + "\n");
    }

    public void deposit(String acntNumber, double amount) {

        BankAccount account = accounts.get(acntNumber);

        if(account == null) {
            System.out.println("No account found!!..\n");
            return;
        }

        account.deposit(amount);
    }

    public void showAccountBalance(String acntNumber) {
        if(!accounts.containsKey(acntNumber)) {
            System.out.println("No Account Found!!!..\n");
            return;
        } else {
            System.out.println("Account Balance :" +
                    accounts.get(acntNumber).getBalance() + "\n");
        }
    }

    public void showAllAccounts() {
        Collection<BankAccount> acnts = accounts.values();

        if(acnts.isEmpty()) {
            System.out.println("No account found!!!\n");
        }

        for(BankAccount account : acnts) {
            System.out.println(account);
        }
    }

    public void transferMoney(String frmAcnt, String toAcnt, double amount) {

        BankAccount sender = accounts.get(frmAcnt);
        BankAccount receiver = accounts.get(toAcnt);

        if(sender == null) {
            System.out.println("Sender account not found!\n");
            return;
        }

        if(receiver == null) {
            System.out.println("Receiver account not found!\n");
            return;
        }

        if(sender.withdraw(amount)) {
            receiver.deposit(amount);
            System.out.println("Money transferred successfully!\n");
        } else {
            System.out.println("Money transfer failed!\n");
        }
    }
}
