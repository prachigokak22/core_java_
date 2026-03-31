package Multithreading;

public class Runnable_Thread implements Runnable{
	
	public static void main(String[] args) {
		Runnable_Thread rt = new Runnable_Thread();
		Thread t= new Thread(rt);
		t.start();
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Runnable Thread");
		
	}

}
