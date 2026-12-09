package com.office.ex;

public class Student implements IStudent, IFireFighter {
	
	//재정의
	@Override
	public void printInfo() {
		System.out.println("~~~");
	
	}

	@Override
	public void doExample() {
		System.out.println("~~~");
		
	}

	@Override
	public void outFire() {
		System.out.println("불을 끈다");
		
	}
	

}
