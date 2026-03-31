package Multithreading;

class Thread_1pra implements Runnable{
	

	public void run() {
		System.out.println("Implements Runnable ");
		
	}
}

public class Thread_practice extends Thread {
	
	public void run() {
		System.out.println("Exxtended Thread");
	}
	
	public static void main(String[] args) {
		Thread_practice t1 = new Thread_practice();
		t1.start();
		Thread t2 = new Thread(new Thread_1pra());
		t2.start();
	}
}
