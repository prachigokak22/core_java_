package While_Loop_Practices;

import java.util.Scanner;

public class product_of_digits {

	
	public product_of_digits() {
		// TODO Auto-generated constructor stub
		
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		
		int product = 1;
		while(num > 0) {
			int digit = num%10;
			product = product * digit;
			num = num /10;
		}
		System.out.println("product of all number : " + product);
	}
	
	public static void main(String[] args) {
		new product_of_digits();
		
	}
}
