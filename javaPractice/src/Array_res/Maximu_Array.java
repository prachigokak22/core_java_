package Array_res;

import java.util.Iterator;
import java.util.Scanner;

public class Maximu_Array {
	void findMax() {
		int arr[]= {1,5,9,8,3,7,11};
		int max =arr[0];
		for (int i = 0; i < arr.length; i++) {
			if(arr[i] > max) {
				max = arr[i];
			}
			
		}
		System.out.println("Max no is: "+max);
	}
	
	
	void FindMaxDynamic () {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter arr size");
		int num = sc.nextInt();
		System.out.println("Enter Array Elemets");
		int arr[] = new int[num];
		int max=arr[0];
		for(int i =0;i<num;i++) {
			arr[i]= sc.nextInt();
			
		}
		for(int i =0;i<num;i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("Max no is:" + max);
	}
	
	public static void main(String[] args) {
		
		new Maximu_Array().FindMaxDynamic();
	}

}
