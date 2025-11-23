package com.Arrays;

public class Pattern1 {

	public static void main(String[] args) {
		int i,j,k;
		char c= 65;
		for(i=1;i<=5;i++)
		{
		for(j=i;j<=5;j++)
		{
		System.out.print(" ");
		}
		for(k=1;k<=i;k++)
		{
		System.out.print(c+" ");
		}
		
		System.out.println( );
	}
	}
}
