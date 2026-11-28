
package com.bank;

import java.util.Scanner;

public class BankAccountTest {

    public static void main(String[] args) {

        Bank bank = new Bank();

        Scanner scan = new Scanner(System.in);

        while(true) {

            System.out.println("-------------------$$$-------------------");
            System.out.println("1.Create Account");
            System.out.println("2.Show Balance");
            System.out.println("3.Withdraw");
            System.out.println("4.Deposit");
            System.out.println("5.Transfer Money");
            System.out.println("6.Show All Accounts");
            System.out.println("7.EXIT");
            System.out.println("-------------------$$$-------------------");

            int opt = scan.nextInt();

            switch(opt) {

                case 1:
                    System.out.println("Enter the name:");
                    String name = scan.next();

                    System.out.println("Enter the minimum amount to deposit:");
                    double balance = scan.nextDouble();

                    if(balance < 1000) {
                        System.out.println("Minimum deposit should be 1000/-\n");
                        break;
                    }

                    System.out.println("Enter the E-mail:");
                    String email = scan.next();

                    System.out.println("Enter the Mobile Number:");
                    String phone = scan.next();

                    BankAccount account =
                            new BankAccount(name, balance, email, phone);

                    bank.openBankAccount(account);
                    break;

                case 2:
                    System.out.println("Enter your Account Number:");
                    String acntNumber = scan.next();

                    bank.showAccountBalance(acntNumber);
                    break;

                case 3:
                    System.out.println("Enter your Account Number:");
                    acntNumber = scan.next();

                    System.out.println("Enter amount:");
                    double amount = scan.nextDouble();

                    bank.withdraw(acntNumber, amount);
                    break;

                case 4:
                    System.out.println("Enter your Account Number:");
                    acntNumber = scan.next();

                    System.out.println("Enter amount to deposit:");
                    amount = scan.nextDouble();

                    bank.deposit(acntNumber, amount);
                    break;

                case 5:
                    System.out.println("Enter Sender Account Number:");
                    String frmAcnt = scan.next();

                    System.out.println("Enter Receiver Account Number:");
                    String toAcnt = scan.next();

                    System.out.println("Enter amount:");
                    amount = scan.nextDouble();

                    bank.transferMoney(frmAcnt, toAcnt, amount);
                    break;

                case 6:
                    bank.showAllAccounts();
                    break;

                case 7:
                    System.out.println("Thank you for using Banking System!");
                    scan.close();
                    return;

                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }
}
