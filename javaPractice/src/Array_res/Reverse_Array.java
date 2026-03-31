package Array_res;

import java.util.Scanner;

public class Reverse_Array {
	public Reverse_Array() {
		// TODO Auto-generated constructor stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Size");
		int num = sc.nextInt();
		System.out.println("Enter Array Elemts");
		int arr[] = new int[num];
		for(int i =0;i<num;i++) {
			arr[i]= sc.nextInt();
		}
		
		for(int i = arr.length-1; i>=0;i--) {
			System.out.println(arr[i] +" ");
		}
	}
	
	public static void main(String[] args) {
		new Reverse_Array();
		
	}

}
