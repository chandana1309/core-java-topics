package com.Arrays;

//object arr = {1,2,new object[]{3,4,new object[]{5,6}}}
public class program {

	public static void main(String[] args) {

		Object[] arr = { 1, 2, new Object[] { 3, 4, new Object[] { 5, 6 } } };

		System.out.println("Values in the nested array:");
		program1(arr);
	}

	public static void program1(Object[] array) {
		for (Object element : array) {
			if (element instanceof Object[]) {
				program1((Object[]) element);
			} else {
				System.out.println(element);
			}
		}
	}
}
