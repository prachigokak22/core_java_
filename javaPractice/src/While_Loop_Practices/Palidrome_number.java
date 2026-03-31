package While_Loop_Practices;

import java.util.Scanner;

public class Palidrome_number {
	
		
	public Palidrome_number() {
		// TODO Auto-generated constructor stub
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the num");
		int num = sc.nextInt();
		int reverse = 0;
		int temp =num;
		
		while(num > 0) {
			int digit = num %10;
			reverse =  reverse*10+digit;
			num = num/10;
		}
		if(temp == reverse) {
			System.out.println("number is palidrome" + temp);
		}
		else {
			System.out.println("Number is not palidrome " + temp);
		}
		
	
	}
	
	public static void main(String[] args) {
	 new Palidrome_number();	
	}

}
