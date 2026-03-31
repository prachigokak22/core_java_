package While_Loop_Practices;

import java.util.Scanner;

//public class oneto10 {
//
//}


public class oneto10 {
	
	public static void Evennumber() {
		int i =1;
		
		
		while(i<= 100) {
		 if (i % 2 ==0) {
			 System.out.println(i);
		}
		 i++;
		}
	}
	
	public static void oddnumber() {
	 
		int i = 1;
		
		while(i<=100) {
			if (i %2 != 0) {
				
				System.out.println(i);
			}
			i++;
		}
	}
	
	
	public static void multiplication() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number for multilication table : ");
		int num = sc.nextInt();
		int i = 1;
		while (i<=10) {
			System.out.println(num + " x  "+ i +" =  "+(num * i));
			i++;
		}
    }

//	public static void Naturalnosum() {
//		 
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter The number for findinf the sum of natural no : ");
//		int num = sc.nextInt();
//		
//		int  i = 0;
//		int sum = 0;
//		
//		while (i<=num) {
//				sum = sum+i;
//				i++;
//		}
//		System.out.println(sum);
//	}
	
	public static void EvenNoSum() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the n number to find the sum of n  even numbers");
		int n = sc.nextInt();
		int i =1;
		int sum =0;
		
		while(i<=n) {
			if (i %2==0) {
				System.out.println(i);
				sum = sum +i;
				
				
			}
			i++;
		}
		System.out.println("Sum of even numbers is" + sum);
		
	}
	
	
	void OddNumSum() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :");
		int num = sc.nextInt();
		
		int i =1;
		int sum = 0;
		
		while(i<=num) {
			if(i %2 !=0) {
				System.out.println(i);
				sum = sum +i;
			}
			i++;
		}
		System.out.println("Sum of odd n  Numbers"+ sum);
		
	}
	
	Scanner sc = new Scanner(System.in);
//	void factorialOfgivNum() {
//		System.out.println("Enter the number for finding the factorial of numers : ");
//		int num = sc.nextInt();
//		int i = 1;
//		int fact = 1;
//		System.out.print("Factoral of" + num +"is :");
//		while(i <=num) {
//			System.out.print(i + " ");
//			fact = fact * i;
//			i++;
//		}
//		System.out.println();
//		System.out.println(fact);
//		
//	}
	
	
	void factorialOfgivNum() {
		System.out.print("Enter the num for finding facoraial nf num :");
	    int num = sc.nextInt();
	    int fact = 1;
	    int i =1;
	    
	    System.out.println("Factorial of "+ num +"is:");
	    
	    while(i <= num) {
	    	System.out.print(i+" ");
	    	fact = fact *i;
	    	i++ ;
	    }
	    System.out.println("sum of Factoral of " + num + "i :s"+ fact);
	}
	
	public static void main(String[] args) {
		//print no 1 to 10 
//		int i =0;
//		int num =10;
//		while(i<=num) {
//			System.out.println(i);
//			i++;
//		}
		
		//print no from 10 down to 1 
		
//		int i =10;
//		int num  = 1;
//		while(i>=num) {
//			System.out.println(i);
//			i--;
//		}
		//3. Print all even numbers between 1 and 100.
		
//		Evennumber();
		
		
//		4. Print all odd numbers between 1 and 100. 
		
//		oddnumber();
		
//		5.5. Print the multiplication table of a given number from n × 1 to n × 10.
//		multiplication();
//		
		//6. Calculate and print the sum of the first n natural numbers.
		
//		Naturalnosum();
		
//		7. Calculate the sum of all even numbers from 1 up to n.
//		EvenNoSum();
		
//		8. Calculate the sum of all odd numbers from 1 up to n.
		oneto10 c1 = new oneto10();
//		c1.OddNumSum();
		
//		9. Calculate and print the factorial of a given number.

		oneto10 c2 = new oneto10();
		c2.factorialOfgivNum();
	
	
	
	
	
	
	
	
	}
  
	
}