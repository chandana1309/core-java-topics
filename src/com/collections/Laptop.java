package com.collections;

public class Laptop   {
	String model;
	String brand;
	double price;
	int ram;

	@Override
	public String toString() {
		return "Laptop [model=" + model + ", brand=" + brand + ", price=" + price + ", ram=" + ram + "]";
	}

	public Laptop(String model, String brand, double price, int ram) {
		super();
		this.model = model;
		this.brand = brand;
		this.price = price;
		this.ram = ram;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}

}
