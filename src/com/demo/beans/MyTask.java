package com.demo.beans;

import java.util.concurrent.Callable;

public class MyTask implements Callable<Integer> {
	private int start,end;
	
	public Integer call() throws Exception{
		int sum=0;
		for(int i=start;i<=end;i++)
			sum+=i;
		return sum;
	}
	

	
	

}
