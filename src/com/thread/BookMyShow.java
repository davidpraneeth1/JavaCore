package com.thread;

public class BookMyShow implements Runnable{

	private int available = 2;
	private int wanted;
	
	public BookMyShow(int wanted) {
		super();
		this.wanted = wanted;
	}
	
	@Override
	public synchronized void run() {
		String name = Thread.currentThread().getName();
		if(wanted<=available) {
			System.out.println("Your tickets booked"+name);
			available-=wanted;
		}else {
			System.out.println("No"+name);
		}
	}
	
}
