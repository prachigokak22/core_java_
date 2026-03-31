package Array_res;

import java.util.Scanner;

public class OneD_Array {

	void OneD_Array() {
		//static array
		
		int arr[]= {1,2,3,4,5,6};
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]);
		}
		System.out.println();
	}
	
	void dynamicOnedArr() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter arra size");
		int num = sc.nextInt();
		System.out.println("Enter Array Elements");
		int arr[] = new int[num];
		for(int i =0;i<num;i++) {
			arr[i]= sc.nextInt();
		}
		for(int i =0;i<num;i++) {
			System.out.print(" "+arr[i]+ " ");
		}
		System.out.println();
	}
	
	
	
	public static void main(String[] args) {
	 new OneD_Array().dynamicOnedArr();
		
	}
}
