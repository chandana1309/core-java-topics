package com.languagefundamentals;

import java.util.Scanner;

public class Switchdemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the category 1 for fruits,2 for Veggies, : ");
		String category = sc.next();

		System.out.println("Enter the item : ");
		String item = sc.next();
		String itemname = "";

		switch (category) {
		case "fruits":
			switch (item) {
			case "pne" -> itemname = "Pinepple";
			case "wtr" -> itemname = "Watermelon";
			case "mng" -> itemname = "Mango";
			}

		case "Veggies":
			switch (item) {
			case "tmt" -> itemname = "Tomato";
			case "ptt" -> itemname = "potato";
			case "ldy" -> itemname = "ladyfinger";
			}
			

		}
		System.out.println("Enter the itemname : " + itemname);
	}

}
