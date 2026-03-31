package While_Loop_Practices;

import java.util.Scanner;

public class count_total_digits {
	
	public count_total_digits() {
		// TODO Auto-generated constructor stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		
		int count =0;
		
		while (num > 0) {
			num = num /10;  // remove last digit
			count++;   // increase count
		}
		System.out.println("Count of entered number :" + count);
	}
	
	public static void main(String[] args) {
		new count_total_digits();
		
	}

}
