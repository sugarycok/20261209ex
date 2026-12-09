package com.office.ex;

public class MainClass {
	
	public static void main(String[] args) {
		
		Student student1 = new Student();
		
		IStudent student2 = new Student(); //다영성 + 프로그램을 유연하게 만들기 위해
		
		IFireFighter student3 = new Student();
	}

}
