package Oops_practices;

import java.util.Scanner;

public class Call_Encapsulation {
	public static void main(String[] args) {
		Encapsulation en = new Encapsulation();
//		en.setStudentId(1);
//		en.setStudentMarks(75);
		
//		System.out.println("Student id :"+ en.getStudentId()+"Student marks is :"+en.getStudentMarks());
	
	
		// ✅ Q4: Bank Account
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter ammount to deposite");
		double depositammount = sc.nextDouble();
		en.deposite(depositammount);
		en.getBalance();
		System.out.println("Enter ammount to withdrawl");
		double withammount = sc.nextDouble();
		en.withdrawl(withammount);
		en.getBalance();
		
		
		
	}

}
