package com.Languagefundamentals.methods;

public class TestMethodDemo1 {
	public static void main(String[] args) {
		System.out.println("Main method started");

		System.out.println("Main method ended");
		TestMethodDemo1 t1 = new TestMethodDemo1();
		t1.show();
		t1.welcome();
	}
	void show() {
		System.out.println("Show your id card");
	}
	void welcome() {
		System.out.println("love to India");
	}

}
