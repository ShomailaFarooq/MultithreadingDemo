package com.demo.beans;

public class MyUtility {
	public int factorial(int num) {
		int fact=1;
		for(int i=2;i<=num;i++) {
			fact=fact*i;
		}
		return fact;
	}
	public void printTable(int num) {
		for(int i=1;i<10;i++) {
			System.out.println(num+"*"+i+"="+(num*i));
		}
	}

}
