package com.collections;

public class TestDemoChocolate8 implements Comparable<TestDemoChocolate8> {
	String name;
	String color;
	int rate;
	String texture;

	public TestDemoChocolate8(String name, String color, int rate, String texture) {
		super();
		this.name = name;
		this.color = color;
		this.rate = rate;
		this.texture = texture;
	}

	@Override
	public String toString() {
		return "TestDemoChocolate8 [name=" + name + ", color=" + color + ", rate=" + rate + ", texture=" + texture
				+ "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getRate() {
		return rate;
	}

	public void setRate(int rate) {
		this.rate = rate;
	}

	public String getTexture() {
		return texture;
	}

	public void setTexture(String texture) {
		this.texture = texture;
	}

	@Override
	public int compareTo(TestDemoChocolate8 o) {
		if(this.getRate() < o.getRate()) {
			return -1;
		} else if(this.getRate() > o.getRate()) {
			return 1;
	  }else {
	return 0;
	  }
}

}
