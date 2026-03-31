package Array_res;

import java.util.Scanner;

public class TwoDArray {
	void statictwodArra() {
	int arr[][]= {{1,2,3},{4,5,6}};
    for(int i=0;i<2;i++) {
    	for(int j=0;j<3;j++) {
    		System.out.print(" "+arr[i][j] + " ");
    	}
    	
    	System.out.println();
    }
    
	}
	
	void TwoDDyanamic() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row size");
		int row = sc.nextInt();
		System.out.println("ENter column size");
		int col = sc.nextInt();
		System.out.println("Enter elements");
		int arr[][]= new int[row][col];
		
		for(int i =0;i<row;i++) {
			for(int j =0;j<col;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i =0;i<row;i++) {
			for(int j =0;j<col;j++) {
				System.out.print(" "+arr[i][j] + " ");
			}
		System.out.println();
		}
	}

    public static void main(String[] args) {
		new TwoDArray().TwoDDyanamic();
	}
}
