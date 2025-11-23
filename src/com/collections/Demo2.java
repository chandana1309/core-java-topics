package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Demo2 {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();
		boys.add("Ajay");
		boys.add("Rahul");
		boys.add("pavan");
		boys.add("Varun");
		boys.add("Yash");
//		boys.clear();
		System.out.println(boys.size());

		Collection<String> girls = new ArrayList<>();
		girls.add("Sahithi");
		girls.add("Sindhu");
		girls.add("Leena");
		girls.add("Samatha");

		Collection<String> students = new ArrayList<>();

		students.addAll(boys);
		System.out.println(students.contains("Ajay"));
		System.out.println(students.contains("Yash"));

		students.addAll(girls);
		boys.clear();

		System.out.println(students);

//		for(String st : students){
//			System.out.println(st);
//		}

	}

}
