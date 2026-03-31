package Array_res;

import java.util.Scanner;

public class Sum_array {
 
	void Sum_array() {
		int arr[]= {1,2,3,4,5,6};
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
			
		}
		System.out.println(sum);
	}
	
	void dynamicArraySum () {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array size");
		int num = sc.nextInt();
		System.out.println("Enter Array Elemts");
		int arr[]= new int[num];
		int sum = 0;
		for(int i =0;i<num;i++) {
			arr[i]= sc.nextInt();
		}
		for(int i =0;i<num;i++) {
			sum += arr[i];
		}
		System.out.println(sum);
	}
	
	
	public static void main(String[] args) {
		new Sum_array().dynamicArraySum();
		
	}
}
