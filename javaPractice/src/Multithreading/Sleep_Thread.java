package Multithreading;

import java.util.Iterator;

public class Sleep_Thread extends Thread {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
		for(int i =0;i<=5;i++) {
			System.out.println(i);
			try {
				Thread.sleep(2500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public static void main(String[] args) {
		Sleep_Thread s1 = new Sleep_Thread();
		s1.start();
	}
	
}
