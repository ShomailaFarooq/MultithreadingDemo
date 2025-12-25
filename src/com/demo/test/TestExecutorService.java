package com.demo.test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TestExecutorService {
	public static void main(String[] args) {
		List<Future> flist=new ArrayList<>();
		ExecutorService es=Executors.newFixedThreadPool(5);
		for(int i=1;i<=91;i=i+10) {
			Future f=es.submit(new MyTask(i,i+9));
			flist.add(f);
		}
		int s=0;
		for(Future f:flist) {
			s=s+(Integer)f.get();
		}
	}

}
