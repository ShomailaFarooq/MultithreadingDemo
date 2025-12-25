package com.demo.test;

import com.demo.beans.MyUtility;
import com.demo.threads.FactorialThread;
import com.demo.threads.PrintTableThread;

public class TestMultiThreading {
public static void main(String[] args) {
	
	MyUtility ob=new MyUtility();
	FactorialThread fth=new FactorialThread(ob);
	fth.start();

	
	int num=7;
	PrintTableThread pth1=new PrintTableThread(ob,num);
	pth1.start();
	
	
	num=3;
	PrintTableThread pth2=new PrintTableThread(ob,num);
	pth2.start();
	
	System.out.println("in main after thread");
	System.out.println("in main after thread");
	System.out.println("end of main");
	try {
		fth.join(300);
		pth1.join();
		pth2.join();
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	System.out.println("end of main");
	
	
}

//singlethreaded blocking code
	//System.out.println("factorial = "+ob.factorial(5));
	//ob.printTable(num);
	//ob.printTable(num);
}
