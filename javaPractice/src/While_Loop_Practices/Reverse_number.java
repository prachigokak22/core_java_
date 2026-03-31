package While_Loop_Practices;

import java.util.Scanner;

public class Reverse_number {
	
	
	public Reverse_number() {
		// TODO Auto-generated constructor stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num  : ");
		int num = sc.nextInt();
		int  reverse = 0;
		while(num > 0) {
				int digit = num %10;
				reverse = reverse *10 + digit;
				num = num /10;
		}
		System.out.println("Reverse Number is :"+reverse);
	}
		
 public static void main(String[] args) { 
	 
	new Reverse_number();
}
}
