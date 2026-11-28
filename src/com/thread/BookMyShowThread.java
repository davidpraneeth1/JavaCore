package com.thread;

import com.bank.Bank;
import com.bank.BankAccount;

public class BookMyShowThread {

	public static void main(String[] args) {
		
		BookMyShow obj = new BookMyShow(1);
		
		 Thread t1 = new Thread(obj,"Deva");
		 Thread t2 = new Thread(obj,"David");
		 Thread t3 = new Thread(obj,"Rahul");
		 
		 t1.start();
		 t2.start();
		 t3.start();
		 

	}

}
