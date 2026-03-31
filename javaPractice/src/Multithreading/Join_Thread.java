package Multithreading;

import java.util.Iterator;

public class Join_Thread extends Thread {
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
//		super.run();
		System.out.println("Thread Execution");
		for (int i =0;i<=5;i++) {
			System.out.println(i);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	
	
	public static void main(String[] args) throws Exception {
	
		Join_Thread j1 = new Join_Thread();
		j1.start();
		j1.join();
		
		Join_Thread j2 = new Join_Thread();
		j2.start();
		
	}

}
