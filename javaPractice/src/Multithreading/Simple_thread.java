package Multithreading;

public class Simple_thread extends Thread {
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
//		super.run();
		System.out.println("Thread  running");
	}
	
	public static void main(String[] args) {
		Simple_thread th = new Simple_thread();
		th.start();
				
	
}

}
