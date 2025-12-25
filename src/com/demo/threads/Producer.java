package com.demo.threads;

import java.util.Scanner;

import com.demo.beans.Storage;

public class Producer extends Thread {
	private Storage s;
	

	public Producer(Storage s) {
		super();
		this.s = s;
	}


	public void run() {
		String ans="n";
		Scanner sc=new Scanner(System.in);
		//for(int i=0;i<10;i++)
		do{
			System.out.println("enter number");
			int i=sc.nextInt();
			s.put(i);
			System.out.println("continue(y/n)");
			ans=sc.next();
	}while(ans.equals("y"));
		s.setEndJob(true);
		System.out.println("end of producer");
	}
}


