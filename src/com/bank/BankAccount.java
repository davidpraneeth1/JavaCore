
package com.bank;

public class BankAccount {
    @Override
	public String toString() {
		return "BankAccount [acntNumber=" + acntNumber + ", holderName=" + holderName + ", balance=" + balance
				+ ", email=" + email + ", phone=" + phone + "]";
	}

	private String acntNumber;
    private String holderName;
    private double balance;
    private String email;
    private String phone;

    private static final double BALANCE_LIMIT = 1000.00;
    private static int generateAcntNumber = 101;

    public BankAccount(String holderName, double balance, String email, String phone) {
        super();
        this.acntNumber = String.valueOf(generateAcntNumber++);
        this.holderName = holderName;
        this.email = email;
        this.phone = phone;

        if(balance < BALANCE_LIMIT) {
            System.out.println("Minimum opening balance is 1000\n");
            this.balance = BALANCE_LIMIT;
        } else {
            this.balance = balance;
        }
    }

    public String getAcntNumber() {
        return acntNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public double getBalance() {
        return balance;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean withdraw(double amount) {
        if(amount <= 0) {
            System.out.println("Invalid amount!!!\n");
            return false;
        }

        if(amount > balance) {
            System.out.println("Indufficient Funds!!!\n");
            return false;
        }

        if(balance - amount < BALANCE_LIMIT) {
            System.out.println("Insufficient funds!!!\n");
            return false;
        }

        balance = balance - amount;
        return true;
    }

    public void deposit(double amount) {
        if(amount <= 0) {
            System.out.println("Invalid amount!!!\n");
            return;
        }

        balance += amount;
        System.out.println("Amount deposited successfully\n");
        System.out.println("Updated Balance:" + balance + "\n");
    }
}
