package com.Arrays;

import java.util.Scanner;

public class Array2 {
//       find print event
	public static void main(String[] args) {
		
//		int []a= {1,2,3,4,5};
//		int [][] arr= {
//						{1,2} ,//0
//						{3,4},//1
//						{5,6}//2
//		              };
	
		int [][] arr=new int[2][3];
		Scanner sc = new Scanner(System.in);
		System.out.println("enter array values::");
		for (int i = 0; i < arr.length; i++) {
//			i=1
			for(int j=0;j<arr[i].length;j++) {
				
				arr[i][j]=sc.nextInt();
			}
		}

//		System.out.println("length:"+arr[1].length);
		
		for(int i=0;i<arr.length;i++) {
			
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		sc.close();
	}
	
}
