package com.demo.threads;

import com.demo.beans.MyUtility;

public class PrintTableThread extends Thread {
	private MyUtility ob;
	private int num;
	
	
	public void run() {
		ob.printTable(num);
	}

	
	public PrintTableThread(MyUtility ob2, int num2) {
		super();
		this.ob = ob2;
		this.num=num2;}

}
